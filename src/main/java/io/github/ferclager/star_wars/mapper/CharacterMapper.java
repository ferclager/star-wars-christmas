package io.github.ferclager.star_wars.mapper;

import io.github.ferclager.star_wars.domain.CharacterSW;
import io.github.ferclager.star_wars.dto.CharacterDto;

public class CharacterMapper {

    private CharacterMapper() {}

    public static CharacterDto toDto(CharacterSW entity) {
        return new CharacterDto(
                entity.getId(),
                entity.getName(),
                entity.getSpecies(),
                entity.getPlanet(),
                entity.getQuotes()
        );
    }

    public static CharacterSW toEntity(CharacterDto dto) {
        return CharacterSW.builder()
                .id(dto.id())
                .name(dto.name())
                .species(dto.species())
                .planet(dto.planet())
                .quotes(dto.quotes())
                .build();
    }

    public static void updateEntity(CharacterSW entity, CharacterDto dto) {
        entity.setName(dto.name());
        entity.setSpecies(dto.species());
        entity.setPlanet(dto.planet());
        entity.setQuotes(dto.quotes());
    }
}
