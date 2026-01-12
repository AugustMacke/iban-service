package iban.delivery;

import iban.model.iban.IbanValidationResult;
import iban.model.iban.IbanValidationService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@CrossOrigin
public class IbanController {

    private final IbanValidationService ibanValidationService;

    @GetMapping("/v1/iban/validate")
    IbanValidationResult validate(
        @RequestParam
        String iban) {

        return ibanValidationService.validateUserInput(iban);
    }
}
