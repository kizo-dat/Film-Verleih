package de.verleihsystem.film.adapter.in.web;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import de.verleihsystem.film.domain.aggregates.Film;
import de.verleihsystem.film.factory.TestdatenFilmFactory;

public class FilmDtoMapperTest {
    private final FilmDtoMapper mapper = Mappers.getMapper(FilmDtoMapper.class);

    @Test
    void testToFilmDto() {
        Film film = TestdatenFilmFactory.metropolis();
        FilmDto erwartet = new FilmDto(1L, "Metropolis", "Science-Fiction", 1927, "Fritz Lang", 6);

        assertEquals(erwartet, mapper.filmToDto(film));
    }

    @Test
    void testToFilmDtos() {
        List<Film> filme = List.of(
                TestdatenFilmFactory.metropolis(),
                TestdatenFilmFactory.dasBoot());

        List<FilmDto> erwartet = List.of(
                new FilmDto(1L, "Metropolis", "Science-Fiction", 1927, "Fritz Lang", 6),
                new FilmDto(2L, "Das Boot", "Kriegsfilm", 1981, "Wolfgang Petersen", 12));

        assertEquals(erwartet, mapper.filmToDtos(filme));
    }
}
