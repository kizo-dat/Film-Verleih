package de.verleihsystem.film.adapter.out.persistence;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import de.verleihsystem.film.domain.Film;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.ERROR)
interface FilmJpaMapper {
    
    Film toFilm(FilmJpaEntity entity);
    List<Film> toFilme(List<FilmJpaEntity> entities);
}
