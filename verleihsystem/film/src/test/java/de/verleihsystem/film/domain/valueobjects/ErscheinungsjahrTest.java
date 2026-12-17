package de.verleihsystem.film.domain.valueobjects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ErscheinungsjahrTest {

    @ParameterizedTest
    @ValueSource(ints = {1888, 1927, 2100})
    void jahrVon1888Bis2100IstErlaubt(int wert) {
        assertEquals(wert, new Erscheinungsjahr(wert).wert());
    }

    @ParameterizedTest
    @ValueSource(ints = {1887, 2101})
    void jahrAusserhalbIstNichtErlaubt(int wert) {
        assertThrows(IllegalArgumentException.class, () -> new Erscheinungsjahr(wert));
    }
}
