package de.verleihsystem.film.application.ports;

import java.util.List;

import de.verleihsystem.film.domain.aggregates.Film;

public interface FilmeLaden {
    List<Film> ladeAlleFilme();
}
