package iban.infrastructure;

import lombok.AllArgsConstructor;
import iban.model.country.Country;
import iban.model.persistence.CountryPersistence;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@AllArgsConstructor
@Service
public class CountryPersistenceService implements CountryPersistence {

    private final CountryRepository countryRepository;

    @Override
    public void save(Country country) {
        countryRepository.save(country);
    }

    @Override
    public Set<Country> findAll() {
        return new HashSet<>(countryRepository.findAll());
    }

    @Override
    public Optional<Country> findByCode(String identificationCode) {
        return Optional.ofNullable(countryRepository.findByCode(identificationCode));
    }
}
