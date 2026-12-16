package de.verleihsystem.film.adapter.out.persistence;

import java.util.List;

import org.springframework.stereotype.Repository;

import de.verleihsystem.film.application.port.out.FilmeLaden;
import de.verleihsystem.film.domain.Film;

@Repository
public class InMemoryFilmAdapter implements FilmeLaden {
    
    @Override
    public List<Film> ladeAlleFilme() {
        return List.of(
                new Film(1L, "Metropolis", "Science-Fiction", 1927, "Fritz Lang", 6),
                new Film(2L, "Das Boot", "Kriegsfilm", 1981, "Wolfgang Petersen", 12));
    }
}
