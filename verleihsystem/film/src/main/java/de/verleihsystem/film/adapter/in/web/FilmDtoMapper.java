package de.verleihsystem.film.adapter.in.web;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import de.verleihsystem.film.domain.Film;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.ERROR)
interface FilmDtoMapper {
    
    FilmDto toFilmDto(Film film);

    List<FilmDto> toFilmDtos(List<Film> filme);
}
