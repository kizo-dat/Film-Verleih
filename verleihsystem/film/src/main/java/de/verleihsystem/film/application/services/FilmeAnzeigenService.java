package de.verleihsystem.film.application.services;

import java.util.List;

import org.springframework.stereotype.Service;

import de.verleihsystem.film.application.ports.FilmeLaden;
import de.verleihsystem.film.application.usecases.FilmeAnzeigen;
import de.verleihsystem.film.domain.aggregates.Film;

@Service
public class FilmeAnzeigenService implements FilmeAnzeigen {
    private final FilmeLaden filmeLaden;

    public FilmeAnzeigenService(FilmeLaden filmeLaden) {
        this.filmeLaden = filmeLaden;
    }

    @Override
    public List<Film> alleFilme() {
        return filmeLaden.ladeAlleFilme();
    }
    
}
