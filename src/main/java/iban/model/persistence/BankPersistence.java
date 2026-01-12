package iban.model.persistence;

import iban.model.bank.Bank;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface BankPersistence {
    void save(Bank bank);

    Set<Bank> findAll();

    Optional<Bank> findByBankCode(String bankCode);

    Optional<Bank> findById(UUID id);
}
