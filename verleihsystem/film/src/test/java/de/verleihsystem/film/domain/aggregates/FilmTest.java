package de.verleihsystem.film.domain.aggregates;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import de.verleihsystem.film.domain.valueobjects.Erscheinungsjahr;
import de.verleihsystem.film.domain.valueobjects.Fsk;
import de.verleihsystem.film.domain.valueobjects.Genre;
import de.verleihsystem.film.domain.valueobjects.Regisseur;
import de.verleihsystem.film.domain.valueobjects.Titel;
import de.verleihsystem.film.factory.TestdatenFilmFactory;

class FilmTest {

    @Test
    void filmeMitGleicherIdSindGleich() {
        Film original = TestdatenFilmFactory.metropolis();
        Film umbenannt = TestdatenFilmFactory.film(1L, "Metropolis (restauriert)", "Science-Fiction", 1927, "Fritz Lang", 6);

        assertEquals(original, umbenannt);
    }

    @Test
    void filmOhneIdIstNichtErlaubt() {
        NullPointerException fehler = assertThrows(
        NullPointerException.class,
        () -> new Film(null, new Titel("Metropolis"), new Genre("Science-Fiction"),
                new Erscheinungsjahr(1927), new Regisseur("Fritz Lang"), new Fsk(6)));

        assertEquals("id fehlt", fehler.getMessage());
    }

    @Test
    void filmIstErstAbSeinerFskFreigegeben() {
        Film film = TestdatenFilmFactory.dasBoot();

        assertFalse(film.istFreigegebenFuer(11));
        assertTrue(film.istFreigegebenFuer(12));
    }
}
