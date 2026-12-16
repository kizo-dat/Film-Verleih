package de.verleihsystem.film.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import de.verleihsystem.film.application.port.in.FilmeAnzeigen;
import de.verleihsystem.film.application.port.out.FilmeLaden;
import de.verleihsystem.film.domain.Film;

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
