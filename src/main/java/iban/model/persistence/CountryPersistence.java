package iban.model.persistence;

import iban.model.country.Country;

import java.util.Optional;
import java.util.Set;

public interface CountryPersistence {
    void save(Country country);

    Set<Country> findAll();

    Optional<Country> findByCode(String code);
}
