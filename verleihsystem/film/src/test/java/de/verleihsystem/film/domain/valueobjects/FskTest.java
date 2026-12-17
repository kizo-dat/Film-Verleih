package de.verleihsystem.film.domain.valueobjects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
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

    @ParameterizedTest
    @CsvSource({
            "0,  0,  true",
            "12, 11, false",
            "12, 12, true",
            "12, 13, true",
            "18, 17, false",
            "18, 18, true"
    })
    void prueftDasAlter(int fsk, int alter, boolean erwartet) {
        assertEquals(erwartet, new Fsk(fsk).istFreigegebenFuer(alter));
    }
}
