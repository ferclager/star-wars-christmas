package io.github.ferclager.star_wars.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class CharacterSW {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String species;
    private String planet;
    private String quotes;

    @Builder
    public CharacterSW(Long id, String name, String species,
                       String planet, String quotes) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.planet = planet;
        this.quotes = quotes;
    }
}
