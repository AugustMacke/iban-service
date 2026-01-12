package iban.model.persistence;

import java.util.Optional;
import java.util.Set;

import iban.model.iban.Iban;

public interface IbanPersistence {

    void save(Iban iban);

    Set<Iban> findAll();

    Optional<Iban> findByAccountNumber(String accountNumber);
}
