package io.github.ferclager.star_wars.dto;

public record CharacterDto(
        Long id,
        String name,
        String species,
        String planet,
        String quotes
) {
}
