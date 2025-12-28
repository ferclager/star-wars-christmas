package io.github.ferclager.star_wars.service;

import io.github.ferclager.star_wars.domain.CharacterSW;
import io.github.ferclager.star_wars.dto.CharacterDto;
import io.github.ferclager.star_wars.mapper.CharacterMapper;
import io.github.ferclager.star_wars.repository.CharacterRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CharacterService {
    private final CharacterRepository repository;

    public CharacterService(CharacterRepository repository) {
        this.repository = repository;
    }

    public Page<CharacterDto> findAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(CharacterMapper::toDto);
    }

    public CharacterDto findById(Long id) {
        CharacterSW characterSW = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Character not found"));
        return CharacterMapper.toDto(characterSW);
    }

    public CharacterDto create(CharacterDto dto) {
        CharacterSW saved = repository.save(
                CharacterMapper.toEntity(dto)
        );

        return CharacterMapper.toDto(saved);
    }

    public CharacterDto update(Long id, CharacterDto dto) {
        CharacterSW character = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Character not found"));

        CharacterMapper.updateEntity(character, dto);
        return CharacterMapper.toDto(repository.save(character));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Character not found");
        }
        repository.deleteById(id);
    }

}
