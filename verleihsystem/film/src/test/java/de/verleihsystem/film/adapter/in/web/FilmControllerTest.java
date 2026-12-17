package de.verleihsystem.film.adapter.in.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import de.verleihsystem.film.domain.aggregates.Film;
import de.verleihsystem.film.factory.TestdatenFilmFactory;

public class FilmControllerTest {
    @Test
    void liefertAlleFilmeAlsJson() throws Exception {
        // 1. Vorbereiten
        Film film = TestdatenFilmFactory.metropolis();
        FilmController controller = new FilmController(
                () -> List.of(film), Mappers.getMapper(FilmDtoMapper.class));
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        // 2. Anfrage schicken und 3. Antwort prüfen
        mockMvc.perform(get("/api/filme"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].titel").value("Metropolis"))
                .andExpect(jsonPath("$[0].regisseur").value("Fritz Lang"));
    }
}
