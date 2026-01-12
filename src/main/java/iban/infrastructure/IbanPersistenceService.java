package iban.infrastructure;

import lombok.AllArgsConstructor;
import iban.model.iban.Iban;
import iban.model.persistence.IbanPersistence;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@AllArgsConstructor
@Service
public class IbanPersistenceService implements IbanPersistence {

    private final IbanRepository ibanRepository;

    @Override
    public void save(Iban iban) {
        ibanRepository.save(iban);
    }

    @Override
    public Set<Iban> findAll() {
        return new HashSet<>(ibanRepository.findAll());
    }

    @Override
    public Optional<Iban> findByAccountNumber(String accountNumber) {
        return Optional.of(ibanRepository.findByAccountNumber(accountNumber));
    }
}
