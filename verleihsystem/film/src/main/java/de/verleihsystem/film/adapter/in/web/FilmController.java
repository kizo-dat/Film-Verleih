package de.verleihsystem.film.adapter.in.web;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.verleihsystem.film.application.usecases.FilmeAnzeigen;

@RestController
@RequestMapping("/api/filme")
class FilmController {

    private final FilmeAnzeigen filmeAnzeigen;
    private final FilmDtoMapper mapper;
    
    FilmController(FilmeAnzeigen filmeAnzeigen, FilmDtoMapper filmDtoMapper) {
        this.filmeAnzeigen = filmeAnzeigen;
        this.mapper = filmDtoMapper;
    }

    @GetMapping
    List<FilmDto> alleFilme() {
        return mapper.filmToDtos(filmeAnzeigen.alleFilme());
    }
}
