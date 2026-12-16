package de.verleihsystem.film.application.port.out;

import java.util.List;

import de.verleihsystem.film.domain.Film;

public interface FilmeLaden {
    List<Film> ladeAlleFilme();
}
