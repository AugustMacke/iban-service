package iban.model.country;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@ToString
public class CountryCreationResult {

    private final Country country;
    private final CountryCreationFailure failure;
}
