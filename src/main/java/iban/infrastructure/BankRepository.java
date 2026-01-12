package iban.infrastructure;

import iban.model.bank.Bank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;
import java.util.UUID;

public interface BankRepository extends JpaRepository<Bank, UUID> {
    Set<Bank> findByIdentificationCode(String identificationCode);
}
