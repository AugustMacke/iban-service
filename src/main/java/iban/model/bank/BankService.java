package iban.model.bank;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import iban.model.country.Country;
import iban.model.persistence.BankPersistence;
import iban.model.persistence.CountryPersistence;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@AllArgsConstructor
@Service
public class BankService {

    private final BankPersistence persistence;
    private final CountryPersistence countryPersistence;

    public BankCreationResult create(String name, String bankCode, UUID countryId) {
        if (!StringUtils.hasText(name)) {
            return BankCreationResult.builder().failure(BankCreationFailure.INVALID_NAME).build();
        }
        if (!StringUtils.hasText(bankCode)) {
            return BankCreationResult.builder().failure(BankCreationFailure.INVALID_CODE).build();
        }
        String formattedCode = bankCode.trim();
        if (persistence.findByBankCode(formattedCode).isPresent()) {
            return BankCreationResult.builder().failure(BankCreationFailure.ALREADY_EXISTS).build();
        }

        Optional<Country> country = countryPersistence.findById(countryId);
        if (country.isEmpty()) {
            return BankCreationResult.builder().failure(BankCreationFailure.COUNTRY_NOT_FOUND).build();
        }

        Bank bank = Bank.builder()
            .id(UUID.randomUUID())
            .name(name)
            .bankCode(formattedCode)
            .country(country.get())
            .build();
        persistence.save(bank);
        return BankCreationResult.builder().bank(bank).build();
    }

    public Optional<Bank> findById(UUID id) {
        return persistence.findById(id);
    }

    public Set<Bank> findAll() {
        return persistence.findAll();
    }
}
