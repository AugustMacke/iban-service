package iban.model.bank;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import iban.model.country.Country;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@Entity
@ToString
public class Bank {
    @Id
    private UUID id;
    private String name;
    private String identificationCode;

    @ManyToOne
    private Country country;
}
