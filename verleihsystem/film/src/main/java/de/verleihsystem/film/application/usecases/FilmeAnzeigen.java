package de.verleihsystem.film.application.usecases;

import java.util.List;

import de.verleihsystem.film.domain.aggregates.Film;

public interface FilmeAnzeigen {
    List<Film> alleFilme();
}
