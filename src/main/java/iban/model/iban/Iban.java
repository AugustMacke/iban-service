package iban.model.iban;

import java.util.UUID;

import iban.model.bank.Bank;
import iban.model.country.Country;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@Entity
@ToString
public class Iban {

    public static final int MAX_IBAN_LENGTH = 30;
    public static final int MIN_IBAN_LENGTH = 15;
    public static final char ACCOUNT_TYPE_IDENTIFIER = 'd';
    public static final char BANK_IDENTIFIER = 'b';
    public static final char ACCOUNT_NUMBER_IDENTIFIER = 'k';
    public static final char CONTROL_CHARACTERS_IDENTIFIER = 'K';
    public static final char REGIONAL_CODE_IDENTIFIER = 'r';
    public static final char OTHERS_IDENTIFIER = 'X';

    @Id
    private UUID id;
    private String accountType;
    private Integer checksum;
    private String bankIdentifier;
    private String accountNumber;
    private String controlCharacters;
    private String regionalCode;
    private String others;

    @ManyToOne
    private Country country;

    @ManyToOne
    private Bank bank;

    public static Iban createIban(String sanitizedInput, Country country, Bank bank, Integer checksum) {
        String ibanFormat = country.getIbanFormat().replaceAll("\\s+", "");
        String accountType = extractByIdentifier(sanitizedInput, ibanFormat, ACCOUNT_TYPE_IDENTIFIER);
        String bankIdentifier = extractByIdentifier(sanitizedInput, ibanFormat, BANK_IDENTIFIER);
        String accountNumber = extractByIdentifier(sanitizedInput, ibanFormat, ACCOUNT_NUMBER_IDENTIFIER);
        String controlCharacters = extractByIdentifier(sanitizedInput, ibanFormat, CONTROL_CHARACTERS_IDENTIFIER);
        String regionalCode = extractByIdentifier(sanitizedInput, ibanFormat, REGIONAL_CODE_IDENTIFIER);
        String others = extractByIdentifier(sanitizedInput, ibanFormat, OTHERS_IDENTIFIER);

        return Iban.builder()
            .country(country)
            .bank(bank)
            .accountType(accountType)
            .checksum(checksum)
            .bankIdentifier(bankIdentifier)
            .accountNumber(accountNumber)
            .controlCharacters(controlCharacters)
            .regionalCode(regionalCode)
            .others(others)
            .build();
    }

    private static String extractByIdentifier(String sanitizedInput, String ibanFormat, char identifier) {
        int indexStart = ibanFormat.indexOf(identifier);
        int indexEnd = ibanFormat.lastIndexOf(identifier) + 1;
        if (sanitizedInput.length() < indexEnd || indexStart == -1 || indexEnd == 0) {
            return null;
        }
        return sanitizedInput.substring(indexStart, indexEnd);
    }

}
