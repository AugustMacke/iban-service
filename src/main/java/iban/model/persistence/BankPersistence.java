package iban.model.persistence;

import iban.model.bank.Bank;

import java.util.Optional;
import java.util.Set;

public interface BankPersistence {
    void save(Bank bank);

    Set<Bank> findAll();

    Optional<Bank> findByIdentificationCode(String identificationCode);
}
