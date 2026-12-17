package de.verleihsystem.film.domain.valueobjects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class RegisseurTest {

    @Test
    void maximaleLaengeIstErlaubt() {
        String wert = "a".repeat(255);

        assertEquals(wert, new Regisseur(wert).wert());
    }

    @Test
    void zuLangIstNichtErlaubt() {
        String wert = "a".repeat(256);

        assertThrows(IllegalArgumentException.class, () -> new Regisseur(wert));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "   "})
    void leerIstNichtErlaubt(String wert) {
        assertThrows(IllegalArgumentException.class, () -> new Regisseur(wert));
    }
}
