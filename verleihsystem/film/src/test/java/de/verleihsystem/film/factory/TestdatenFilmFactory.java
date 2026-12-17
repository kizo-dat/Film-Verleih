package de.verleihsystem.film.factory;

import de.verleihsystem.film.domain.aggregates.Film;
import de.verleihsystem.film.domain.valueobjects.Erscheinungsjahr;
import de.verleihsystem.film.domain.valueobjects.FilmId;
import de.verleihsystem.film.domain.valueobjects.Fsk;
import de.verleihsystem.film.domain.valueobjects.Genre;
import de.verleihsystem.film.domain.valueobjects.Regisseur;
import de.verleihsystem.film.domain.valueobjects.Titel;

public final class TestdatenFilmFactory {
    
    private TestdatenFilmFactory() {
        // private constructor to prevent instantiation
    }

    public static Film metropolis() {
        return film(1L, "Metropolis", "Science-Fiction", 1927, "Fritz Lang", 6);
    }

    public static Film dasBoot() {
        return film(2L, "Das Boot", "Kriegsfilm", 1981, "Wolfgang Petersen", 12);
    }

    public static Film film(long id, String titel, String genre,
                            int erscheinungsjahr, String regisseur, int fsk) {
        return new Film(
                new FilmId(id),
                new Titel(titel),
                new Genre(genre),
                new Erscheinungsjahr(erscheinungsjahr),
                new Regisseur(regisseur),
                new Fsk(fsk));
    }
}
