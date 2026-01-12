package iban.infrastructure;

import iban.model.iban.Iban;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IbanRepository extends JpaRepository<Iban, UUID> {
    Iban findByAccountNumber(String accountNumber);
}
