package iban.delivery;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import iban.model.bank.Bank;
import iban.model.bank.BankCreationResult;
import iban.model.bank.BankService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@CrossOrigin
public class BankController {

    private final BankService bankService;

    @PostMapping("/v1/bank")
    BankCreationResult create(
        @RequestParam
        String name,
        @RequestParam
        String bankCode,
        @RequestParam
        UUID countryId) {
        return bankService.create(name, bankCode, countryId);
    }

    @GetMapping("/v1/bank/{id}")
    Bank get(
        @PathVariable
        UUID id) {
        return bankService.findById(id).orElse(null);
    }

    @GetMapping("/v1/banks")
    List<Bank> getAll() {
        return bankService.findAll().stream().sorted(Comparator.comparing(Bank::getName)).toList();
    }
}
