package iban.model.country;

import lombok.AllArgsConstructor;
import iban.model.persistence.CountryPersistence;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Set;
import java.util.UUID;

@AllArgsConstructor
@Service
public class CountryService {
    private final CountryPersistence persistence;

    public CountryCreationResult create(String name, String code) {
        if (!StringUtils.hasText(name)) {
            return CountryCreationResult.INVALID_NAME;
        }

        if (!StringUtils.hasText(code)) {
            return CountryCreationResult.INVALID_CODE;
        }
        // TODO: Check country code

        if (persistence.findByCode(code).isPresent()) {
            return CountryCreationResult.ALREADY_EXISTS;
        }
        Country country = Country.builder()
                .id(UUID.randomUUID())
                .name(name)
                .code(code)
                .build();
        persistence.save(country);
        return CountryCreationResult.SUCCESS;
    }

    public Set<Country> findAll() {
        return persistence.findAll();
    }
}
