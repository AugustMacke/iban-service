package iban.model.iban;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import iban.model.bank.Bank;
import iban.model.country.Country;
import iban.model.persistence.BankPersistence;
import iban.model.persistence.CountryPersistence;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import static iban.model.iban.Iban.BANK_IDENTIFIER;
import static iban.model.iban.Iban.MAX_IBAN_LENGTH;
import static iban.model.iban.Iban.MIN_IBAN_LENGTH;

@AllArgsConstructor
@Service
@Slf4j
public class IbanValidationService {

    private final CountryPersistence countryPersistence;
    private final BankPersistence bankPersistence;

    public IbanValidationResult validateUserInput(String userInput) {
        log.debug("\n\n###### Validating IBAN user input: {}", userInput);
        IbanValidationResult.IbanValidationResultBuilder resultBuilder = IbanValidationResult.builder();
        Set<IbanValidationIssue> issues = new HashSet<>();
        Set<IbanValidationGeneralIssue> generalIssues = new HashSet<>();
        String sanitizedInput = userInput.replaceAll("\\s+", "").toUpperCase();

        validateLength(sanitizedInput, issues, generalIssues);
        Integer checksum = validateChecksum(sanitizedInput, generalIssues);
        validateCountry(sanitizedInput, resultBuilder, issues, generalIssues, checksum);

        IbanValidationResult result = resultBuilder.issues(issues).generalIssues(generalIssues).build();
        log.info("IBAN validation result for input '{}': {}", userInput, result);
        return result;
    }

    private static Integer validateChecksum(String sanitizedInput, Set<IbanValidationGeneralIssue> generalIssues) {
        if (sanitizedInput.length() < 4) {
            log.info("Sanitized input length {} is less than minimum required for checksum extraction. "
                + "Skipping checksum validation.", sanitizedInput.length());
            return null;
        }
        String checksumStr = sanitizedInput.substring(2, 4);
        Integer inputChecksum = null;
        try {
            inputChecksum = Integer.parseInt(checksumStr);
        } catch (NumberFormatException e) {
            log.info("Failed to parse checksum '{}' as integer. Checksum is not a number.", checksumStr);
            generalIssues.add(IbanValidationGeneralIssue.WRONG_CHECKSUM_FORMAT);
        }
        log.debug("Extracted checksum: {}", inputChecksum);
        return inputChecksum;
    }

    private void validateCountry(String sanitizedInput, IbanValidationResult.IbanValidationResultBuilder resultBuilder,
        Set<IbanValidationIssue> issues, Set<IbanValidationGeneralIssue> generalIssues, Integer checksum) {
        if (sanitizedInput.length() < 2) {
            log.debug("Sanitized input length {} is less than minimum required for country code extraction. "
                + "Skipping country validation.", sanitizedInput.length());
            return;
        }
        String countryCode = sanitizedInput.substring(0, 2);
        Optional<Country> countryOpt = countryPersistence.findByCode(countryCode);
        if (countryOpt.isPresent()) {
            validateCountrySpecifics(sanitizedInput, countryOpt.get(), issues, generalIssues, resultBuilder, checksum);
        } else {
            log.info("No country found for country code '{}'", countryCode);
            generalIssues.add(IbanValidationGeneralIssue.INVALID_COUNTRY_CODE);
        }
    }

    private static void validateLength(String sanitizedInput, Set<IbanValidationIssue> issues,
        Set<IbanValidationGeneralIssue> generalIssues) {
        if (sanitizedInput.length() > MAX_IBAN_LENGTH) {
            log.info("Sanitized input length {} exceeds maximum IBAN length {}", sanitizedInput.length(),
                MAX_IBAN_LENGTH);
            generalIssues.add(IbanValidationGeneralIssue.MAX_LENGTH_EXCEEDED);
        }
        if (sanitizedInput.length() < MIN_IBAN_LENGTH) {
            log.info("Sanitized input length {} is less than minimum IBAN length {}", sanitizedInput.length(),
                MIN_IBAN_LENGTH);
            issues.add(IbanValidationIssue.WRONG_LENGTH);
        }
    }

    private void validateCountrySpecifics(String sanitizedInput, Country country, Set<IbanValidationIssue> issues,
        Set<IbanValidationGeneralIssue> generalIssues, IbanValidationResult.IbanValidationResultBuilder resultBuilder,
        Integer checksum) {
        if (sanitizedInput.length() > country.getIbanLength()) {
            log.info("Sanitized input length {} exceeds maximum IBAN length {} for country {}",
                sanitizedInput.length(), country.getIbanLength(), country.getCode());
            generalIssues.add(IbanValidationGeneralIssue.MAX_LENGTH_EXCEEDED);
        } else if (country.getIbanLength() != sanitizedInput.length()) {
            log.info("Sanitized input length {} does not match required IBAN length {} for country {}",
                sanitizedInput.length(), country.getIbanLength(), country.getCode());
            issues.add(IbanValidationIssue.WRONG_LENGTH);
        }

        Bank bank = null;
        String bankCode = extractBankCode(sanitizedInput, country);
        if (StringUtils.hasText(bankCode)) {
            Optional<Bank> bankOpt = bankPersistence.findByBankCode(bankCode);
            if (bankOpt.isPresent()) {
                bank = bankOpt.get();
                log.debug("Found bank '{}' for bank code '{}'", bank.getName(), bankCode);
            } else {
                log.info("No bank found for bank code '{}' in country '{}'", bankCode, country.getCode());
                generalIssues.add(IbanValidationGeneralIssue.UNKNOWN_BANK_CODE);
            }
        }

        resultBuilder.iban(Iban.createIban(sanitizedInput, country, bank, checksum));
    }

    private String extractBankCode(String sanitizedInput, Country country) {
        String ibanFormat = country.getIbanFormat().replaceAll("\\s+", "");
        int bankCodeStart = ibanFormat.indexOf(BANK_IDENTIFIER);
        int bankCodeEnd = ibanFormat.lastIndexOf(BANK_IDENTIFIER) + 1;
        if (sanitizedInput.length() < bankCodeEnd) {
            return null;
        }
        return sanitizedInput.substring(bankCodeStart, bankCodeEnd);
    }
}
