package de.verleihsystem.film.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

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
}
