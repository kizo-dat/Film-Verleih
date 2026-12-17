package de.verleihsystem.film.adapter.in.web;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import de.verleihsystem.film.domain.aggregates.Film;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.ERROR)
interface FilmDtoMapper {

    @Mapping(target = "id", source = "id.wert")
    @Mapping(target = "titel", source = "titel.wert")
    @Mapping(target = "genre", source = "genre.wert")
    @Mapping(target = "erscheinungsjahr", source = "erscheinungsjahr.wert")
    @Mapping(target = "regisseur", source = "regisseur.wert")
    @Mapping(target = "fsk", source = "fsk.wert")
    FilmDto filmToDto(Film film);

    List<FilmDto> filmToDtos(List<Film> filme);
}
