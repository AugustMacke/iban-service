package iban.infrastructure;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import iban.model.bank.Bank;
import iban.model.persistence.BankPersistence;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class BankPersistenceService implements BankPersistence {

    private final BankRepository bankRepository;

    @Override
    public void save(Bank bank) {
        bankRepository.save(bank);
    }

    @Override
    public Set<Bank> findAll() {
        return new HashSet<>(bankRepository.findAll());
    }

    @Override
    public Optional<Bank> findByBankCode(String bankCode) {
        return bankRepository.findByBankCode(bankCode).stream().findAny();
    }

    @Override
    public Optional<Bank> findById(UUID id) {
        return bankRepository.findById(id);
    }
}
