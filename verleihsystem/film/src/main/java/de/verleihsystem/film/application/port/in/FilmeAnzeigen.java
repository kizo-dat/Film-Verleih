package de.verleihsystem.film.application.port.in;

import java.util.List;

import de.verleihsystem.film.domain.Film;

public interface FilmeAnzeigen {
    List<Film> alleFilme();
}
