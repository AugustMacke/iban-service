package iban.model.country;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@Entity
@ToString
public class Country {
    @Id
    private UUID id;
    private String name;
    private String code;
    private String ibanFormat;
    private int ibanLength;
}
