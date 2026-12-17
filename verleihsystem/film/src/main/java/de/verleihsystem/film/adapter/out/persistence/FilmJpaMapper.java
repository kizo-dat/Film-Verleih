package de.verleihsystem.film.adapter.out.persistence;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import de.verleihsystem.film.domain.Erscheinungsjahr;
import de.verleihsystem.film.domain.Film;
import de.verleihsystem.film.domain.FilmId;
import de.verleihsystem.film.domain.Fsk;
import de.verleihsystem.film.domain.Genre;
import de.verleihsystem.film.domain.Regisseur;
import de.verleihsystem.film.domain.Titel;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.ERROR)
interface FilmJpaMapper {

    default FilmId toFilmId(Long wert) { return new FilmId(wert); }
    default Titel toTitel(String wert) { return new Titel(wert); }
    default Genre toGenre(String wert) { return new Genre(wert); }
    default Erscheinungsjahr toErscheinungsjahr(int wert) { return new Erscheinungsjahr(wert); }
    default Regisseur toRegisseur(String wert) { return new Regisseur(wert); }
    default Fsk toFsk(int wert) { return new Fsk(wert); }

    Film entityToFilm(FilmJpaEntity entity);

    List<Film> entitiesToFilme(List<FilmJpaEntity> entities);
}
