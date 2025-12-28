package io.github.ferclager.star_wars.config;

import io.github.ferclager.star_wars.dto.CharacterDto;
import io.github.ferclager.star_wars.service.CharacterService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Configuration
@Slf4j
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final CharacterService service;

    @Override
    public void run(String... args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        List<CharacterDto> characterDtoList = mapper.readValue(
                new ClassPathResource("data.json").getInputStream(),
                new TypeReference<List<CharacterDto>>() {
                }
        );

        characterDtoList.forEach(service::create);
        log.info("⭐ {} personajes cargados", characterDtoList.size());
    }
}
