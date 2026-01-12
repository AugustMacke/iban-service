package iban.delivery;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import iban.model.country.Country;
import iban.model.country.CountryCreationResult;
import iban.model.country.CountryService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@CrossOrigin
public class CountryController {

    private final CountryService countryService;

    @PostMapping("/v1/country")
    CountryCreationResult create(
        @RequestParam
        String name,
        @RequestParam
        String countryCode,
        @RequestParam
        String ibanFormat,
        @RequestParam
        int ibanLength) {
        return countryService.create(name, countryCode, ibanFormat, ibanLength);
    }

    @GetMapping("/v1/country/{id}")
    Country get(
        @PathVariable
        UUID id) {
        return countryService.findById(id).orElse(null);
    }

    @GetMapping("/v1/countries")
    List<Country> getAll() {
        return countryService.findAll().stream().sorted(Comparator.comparing(Country::getCode)).toList();
    }
}
