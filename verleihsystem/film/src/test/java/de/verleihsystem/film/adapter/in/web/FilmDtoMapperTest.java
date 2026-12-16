package de.verleihsystem.film.adapter.in.web;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import de.verleihsystem.film.domain.Film;

public class FilmDtoMapperTest {
    private final FilmDtoMapper mapper = Mappers.getMapper(FilmDtoMapper.class);

    @Test
    void testToFilmDto() {
        Film film = new Film(1L, "Metropolis", "Science-Fiction", 1927, "Fritz Lang", 6);
        FilmDto erwartet = new FilmDto(1L, "Metropolis", "Science-Fiction", 1927, "Fritz Lang", 6);

        assertEquals(erwartet, mapper.toFilmDto(film));
    }

    @Test
    void testToFilmDtos() {
        List<Film> filme = List.of(
                new Film(1L, "Metropolis", "Science-Fiction", 1927, "Fritz Lang", 6),
                new Film(2L, "Das Boot", "Kriegsfilm", 1981, "Wolfgang Petersen", 12));

        List<FilmDto> erwartet = List.of(
                new FilmDto(1L, "Metropolis", "Science-Fiction", 1927, "Fritz Lang", 6),
                new FilmDto(2L, "Das Boot", "Kriegsfilm", 1981, "Wolfgang Petersen", 12));

        assertEquals(erwartet, mapper.toFilmDtos(filme));
    }
}
