package io.github.ferclager.star_wars.repository;

import io.github.ferclager.star_wars.domain.CharacterSW;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CharacterRepository extends JpaRepository<CharacterSW, Long> {
}
