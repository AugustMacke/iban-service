package iban.model.bank;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@ToString
public class BankCreationResult {

    private final Bank bank;
    private final BankCreationFailure failure;
}
