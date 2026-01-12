package iban.model.persistence;

import iban.model.country.Country;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface CountryPersistence {
    void save(Country country);

    Set<Country> findAll();

    Optional<Country> findByCode(String code);

    Optional<Country> findById(UUID id);
}
