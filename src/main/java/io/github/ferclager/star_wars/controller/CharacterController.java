package io.github.ferclager.star_wars.controller;

import io.github.ferclager.star_wars.dto.CharacterDto;
import io.github.ferclager.star_wars.service.CharacterService;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/characters")
public class CharacterController {

    private final CharacterService service;

    public CharacterController(CharacterService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<PagedModel<CharacterDto>> findAll(org.springframework.data.domain.Pageable pageable) {
        Page<CharacterDto> page = service.findAll(pageable);
        return ResponseEntity.ok(new PagedModel<>(page));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CharacterDto> findById(@PathVariable Long id) {
        final CharacterDto character = service.findById(id);
        return ResponseEntity.ok(character);
    }

    @PostMapping
    public ResponseEntity<CharacterDto> create(@RequestBody CharacterDto dto) {
        final CharacterDto created = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CharacterDto> update(
            @PathVariable Long id,
            @RequestBody CharacterDto dto
    ) {
        final CharacterDto updated = service.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
