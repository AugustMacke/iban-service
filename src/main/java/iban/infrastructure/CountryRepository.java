package iban.infrastructure;

import java.util.Optional;
import java.util.UUID;

import iban.model.country.Country;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepository extends JpaRepository<Country, UUID> {

    Optional<Country> findByCode(String identificationCode);
}
