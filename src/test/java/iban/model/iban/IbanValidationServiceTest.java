package iban.model.iban;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class IbanValidationServiceTest {

    private static final String VALID_IBAN = "DE89370400440532013000";

    @Autowired
    private IbanValidationService ibanValidationService;

    @Test
    void testSuccess() {
        IbanValidationResult validationResult = ibanValidationService.validateUserInput(VALID_IBAN);
        assertEquals(0, validationResult.getGeneralIssues().size());
        assertEquals(0, validationResult.getIssues().size());
        assertNotNull(validationResult.getIban());
        assertNotNull(validationResult.getIban().getCountry());
        assertEquals("DE", validationResult.getIban().getCountry().getCode());
        assertEquals("37040044", validationResult.getIban().getBankIdentifier());
        assertEquals("0532013000", validationResult.getIban().getAccountNumber());
    }

    @Test
    void testIbanTooLong() {
        IbanValidationResult validationResult = ibanValidationService.validateUserInput(
            "1234567890123456789012345678901");
        assertTrue(validationResult.getGeneralIssues().contains(IbanValidationGeneralIssue.MAX_LENGTH_EXCEEDED));
    }

    @Test
    void testIbanTooShort() {
        IbanValidationResult validationResult = ibanValidationService.validateUserInput("1");
        assertTrue(validationResult.getIssues().contains(IbanValidationIssue.WRONG_LENGTH));
    }

    @Test
    void testWrongChecksum() {
        IbanValidationResult validationResult = ibanValidationService.validateUserInput("AABB123");
        assertTrue(validationResult.getGeneralIssues().contains(IbanValidationGeneralIssue.WRONG_CHECKSUM_FORMAT));
    }

    @Test
    void testInvalidCountry() {
        IbanValidationResult validationResult = ibanValidationService.validateUserInput("AA12123");
        assertTrue(validationResult.getGeneralIssues().contains(IbanValidationGeneralIssue.INVALID_COUNTRY_CODE));
    }

    @Test
    void testExceedCountryLength() {
        IbanValidationResult validationResult = ibanValidationService.validateUserInput(VALID_IBAN + "X");
        assertTrue(validationResult.getGeneralIssues().contains(IbanValidationGeneralIssue.MAX_LENGTH_EXCEEDED));
    }

    @Test
    void testCountryLengthTooShort() {
        IbanValidationResult validationResult = ibanValidationService.validateUserInput(
            VALID_IBAN.substring(0, VALID_IBAN.length() - 1));
        assertTrue(validationResult.getIssues().contains(IbanValidationIssue.WRONG_LENGTH));
    }

    @Test
    void testUnknownBank() {
        IbanValidationResult validationResult = ibanValidationService.validateUserInput("DE00123456780532013000");
        assertTrue(validationResult.getGeneralIssues().contains(IbanValidationGeneralIssue.UNKNOWN_BANK_CODE));
    }
}
