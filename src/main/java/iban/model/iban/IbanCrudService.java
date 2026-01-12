package iban.model.iban;

import lombok.AllArgsConstructor;
import iban.model.persistence.IbanPersistence;
import org.springframework.stereotype.Service;

import java.util.Set;

@AllArgsConstructor
@Service
public class IbanCrudService {
    private final IbanPersistence persistence;

    public void save(Iban iban) {
        // TODO: add validation logic here
        persistence.save(iban);
    }

    public Set<Iban> findAll() {
        return persistence.findAll();
    }
}
