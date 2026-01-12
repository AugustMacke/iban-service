package iban.model.iban;

import java.util.Set;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@ToString
public class IbanValidationResult {

    private final Iban iban;
    private final Set<IbanValidationIssue> issues;
    private final Set<IbanValidationGeneralIssue> generalIssues;
}
