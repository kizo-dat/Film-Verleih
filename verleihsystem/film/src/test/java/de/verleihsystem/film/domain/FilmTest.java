package de.verleihsystem.film.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class FilmTest {

    @Test
    void filmeMitGleicherIdSindGleich() {
        Film original = new Film(1L, "Metropolis", "Science-Fiction", 1927, "Fritz Lang", 6);
        Film umbenannt = new Film(1L, "Metropolis (restauriert)", "Science-Fiction", 1927, "Fritz Lang", 6);

        assertEquals(original, umbenannt);
    }

    @Test
    void filmOhneIdIstNichtErlaubt() {
        NullPointerException fehler = assertThrows(
        NullPointerException.class,
        () -> new Film(null, "Metropolis", "Science-Fiction", 1927, "Fritz Lang", 6));

        assertEquals("id fehlt", fehler.getMessage());
    }
}
