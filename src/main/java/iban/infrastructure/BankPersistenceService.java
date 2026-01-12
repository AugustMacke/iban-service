package iban.infrastructure;

import lombok.AllArgsConstructor;
import iban.model.bank.Bank;
import iban.model.persistence.BankPersistence;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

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
    public Optional<Bank> findByIdentificationCode(String identificationCode) {
        return bankRepository.findByIdentificationCode(identificationCode).stream().findAny();
    }
}
