package de.verleihsystem.film.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class FskTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 6, 12, 16, 18})
    void gueltigeAltersgrenzeIstErlaubt(int wert) {
        assertEquals(wert, new Fsk(wert).wert());
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 7, 17, 19})
    void andereAltersgrenzeIstNichtErlaubt(int wert) {
        assertThrows(IllegalArgumentException.class, () -> new Fsk(wert));
    }
}
