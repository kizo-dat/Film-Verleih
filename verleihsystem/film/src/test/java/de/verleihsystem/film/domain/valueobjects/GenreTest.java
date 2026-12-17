package de.verleihsystem.film.domain.valueobjects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class GenreTest {

    @Test
    void maximaleLaengeIstErlaubt() {
        String wert = "a".repeat(100);

        assertEquals(wert, new Genre(wert).wert());
    }

    @Test
    void zuLangIstNichtErlaubt() {
        String wert = "a".repeat(101);

        assertThrows(IllegalArgumentException.class, () -> new Genre(wert));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "   "})
    void leerIstNichtErlaubt(String wert) {
        assertThrows(IllegalArgumentException.class, () -> new Genre(wert));
    }
}
