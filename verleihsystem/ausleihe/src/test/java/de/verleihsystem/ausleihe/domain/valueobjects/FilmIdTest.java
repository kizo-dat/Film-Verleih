package de.verleihsystem.ausleihe.domain.valueobjects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class FilmIdTest {

    @ParameterizedTest
    @ValueSource(longs = {1, 42})
    void positiveIdIstErlaubt(long wert) {
        assertEquals(wert, new FilmId(wert).wert());
    }

    @ParameterizedTest
    @ValueSource(longs = {0, -1})
    void nullUndNegativeIdSindNichtErlaubt(long wert) {
        assertThrows(IllegalArgumentException.class, () -> new FilmId(wert));
    }
}
