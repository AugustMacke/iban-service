package iban.model.country;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import iban.model.persistence.CountryPersistence;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@AllArgsConstructor
@Service
public class CountryService {

    private final CountryPersistence persistence;

    public CountryCreationResult create(String name, String countryCode, String ibanFormat, int ibanLength) {
        if (!StringUtils.hasText(name)) {
            return CountryCreationResult.builder().failure(CountryCreationFailure.INVALID_NAME).build();
        }
        if (!StringUtils.hasText(countryCode)) {
            return CountryCreationResult.builder().failure(CountryCreationFailure.INVALID_CODE).build();
        }
        String formattedCode = countryCode.trim().toUpperCase();
        if (persistence.findByCode(formattedCode).isPresent()) {
            return CountryCreationResult.builder().failure(CountryCreationFailure.ALREADY_EXISTS).build();
        }
        Country country = Country.builder()
            .id(UUID.randomUUID())
            .name(name)
            .code(formattedCode)
            .ibanFormat(ibanFormat)
            .ibanLength(ibanLength)
            .build();
        persistence.save(country);
        return CountryCreationResult.builder().country(country).build();
    }

    public Optional<Country> findById(UUID id) {
        return persistence.findById(id);
    }

    public Set<Country> findAll() {
        return persistence.findAll();
    }
}
