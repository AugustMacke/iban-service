package iban.infrastructure;

import iban.model.country.Country;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CountryRepository extends JpaRepository<Country, UUID> {
    Country findByCode(String identificationCode);
}
