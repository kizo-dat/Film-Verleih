package de.verleihsystem.film.application.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import de.verleihsystem.film.domain.Film;

public class FilmeAnzeigenServiceTest {
    @Test
    void testAlleFilme() {
        Film film = new Film(1L, "Metropolis", "Science-Fiction", 1927, "Fritz Lang", 6);
        List<Film> filme = List.of(film);
        FilmeAnzeigenService filmeAnzeigenService = new FilmeAnzeigenService(() -> filme);

        assertEquals(filme, filmeAnzeigenService.alleFilme());
    }
}
