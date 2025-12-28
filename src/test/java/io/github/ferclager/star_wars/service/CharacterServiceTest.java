package io.github.ferclager.star_wars.service;

import io.github.ferclager.star_wars.domain.CharacterSW;
import io.github.ferclager.star_wars.dto.CharacterDto;
import io.github.ferclager.star_wars.repository.CharacterRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.doNothing;

@ExtendWith(MockitoExtension.class)
class CharacterServiceTest {

    @Mock
    CharacterRepository repository;

    @InjectMocks
    CharacterService service;

    @Test
    void shouldReturnPagedCharacters_whenFindAllIsCalled() {
        CharacterSW characterSW = CharacterSW.builder()
                .id(1L)
                .name("Luke Skywalker")
                .species("Human")
                .planet("Tatooine")
                .quotes("May the Force be with you")
                .build();

        Page<CharacterSW> page = new PageImpl<>(List.of(characterSW));
        when(repository.findAll(any(Pageable.class))).thenReturn(page);

        Page<CharacterDto> result = service.findAll(PageRequest.of(0, 5));
        assertEquals(1, result.getContent().size());
        assertEquals("Luke Skywalker", result.getContent().getFirst().name());
        verify(repository).findAll(any(Pageable.class));
    }

    @Test
    void shouldReturnCharacterDto_whenFindByIdWithExistingId() {
        CharacterSW character = CharacterSW.builder()
                .id(1L)
                .name("Darth Vader")
                .planet("Tatooine")
                .species("Human")
                .quotes("I am your father")
                .build();

        when(repository.findById(1L)).thenReturn(Optional.of(character));

        CharacterDto result = service.findById(1L);

        assertThat(result).isNotNull();
        assertThat(result.name()).isEqualTo("Darth Vader");
        assertThat(result.id()).isEqualTo(1L);
        verify(repository).findById(1L);
    }

    @Test
    void shouldThrowException_whenDeleteWithNonExistingId() {
        when(repository.existsById(1L)).thenReturn(false);

        assertThatThrownBy(() -> service.delete(1L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Character not found");
    }

    @Test
    void shouldCreateCharacter_whenValidDtoIsProvided() {
        CharacterDto dto = new CharacterDto(
                null,
                "Yoda",
                "Unknown",
                "Dagobah",
                "Do or do not, there is no try"
        );

        CharacterSW savedCharacter = CharacterSW.builder()
                .id(1L)
                .name("Yoda")
                .species("Unknown")
                .planet("Dagobah")
                .quotes("Do or do not, there is no try")
                .build();

        when(repository.save(any(CharacterSW.class))).thenReturn(savedCharacter);

        CharacterDto result = service.create(dto);

        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.name()).isEqualTo("Yoda");
        verify(repository).save(any(CharacterSW.class));
    }

    @Test
    void shouldUpdateCharacter_whenValidDtoAndIdAreProvided() {
        CharacterDto dto = new CharacterDto(
                1L,
                "Leia Organa",
                "Human",
                "Alderaan",
                "Help me, Obi-Wan Kenobi"
        );

        CharacterSW existingCharacter = CharacterSW.builder()
                .id(1L)
                .name("Leia")
                .species("Human")
                .planet("Alderaan")
                .quotes("Old quote")
                .build();

        CharacterSW updatedCharacter = CharacterSW.builder()
                .id(1L)
                .name("Leia Organa")
                .species("Human")
                .planet("Alderaan")
                .quotes("Help me, Obi-Wan Kenobi")
                .build();

        when(repository.findById(1L)).thenReturn(Optional.of(existingCharacter));
        when(repository.save(any(CharacterSW.class))).thenReturn(updatedCharacter);

        CharacterDto result = service.update(1L, dto);

        assertThat(result).isNotNull();
        assertThat(result.name()).isEqualTo("Leia Organa");
        assertThat(result.quotes()).isEqualTo("Help me, Obi-Wan Kenobi");
        verify(repository).findById(1L);
        verify(repository).save(any(CharacterSW.class));
    }

    @Test
    void shouldThrowException_whenUpdateWithNonExistingId() {
        CharacterDto dto = new CharacterDto(
                99L,
                "Unknown",
                "Unknown",
                "Unknown",
                "Unknown"
        );

        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.update(99L, dto))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Character not found");

        verify(repository).findById(99L);
        verify(repository, never()).save(any(CharacterSW.class));
    }

    @Test
    void shouldDeleteCharacter_whenValidIdIsProvided() {
        when(repository.existsById(1L)).thenReturn(true);
        doNothing().when(repository).deleteById(1L);

        service.delete(1L);

        verify(repository).existsById(1L);
        verify(repository).deleteById(1L);
    }



}