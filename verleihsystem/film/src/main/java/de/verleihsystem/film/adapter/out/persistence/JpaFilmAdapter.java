package de.verleihsystem.film.adapter.out.persistence;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import de.verleihsystem.film.application.ports.FilmeLaden;
import de.verleihsystem.film.domain.aggregates.Film;

@Repository
class JpaFilmAdapter implements FilmeLaden {

    private final FilmJpaRepository repository;
    private final FilmJpaMapper mapper;

    JpaFilmAdapter(FilmJpaRepository repository, FilmJpaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<Film> ladeAlleFilme() {
        return mapper.entitiesToFilme(repository.findAll(Sort.by("titel")));
    }
    
}
