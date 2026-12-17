package de.verleihsystem.film.application.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import de.verleihsystem.film.domain.aggregates.Film;
import de.verleihsystem.film.factory.TestdatenFilmFactory;

public class FilmeAnzeigenServiceTest {
    @Test
    void testAlleFilme() {
        Film film = TestdatenFilmFactory.metropolis();
        List<Film> filme = List.of(film);
        FilmeAnzeigenService filmeAnzeigenService = new FilmeAnzeigenService(() -> filme);

        assertEquals(filme, filmeAnzeigenService.alleFilme());
    }
}
