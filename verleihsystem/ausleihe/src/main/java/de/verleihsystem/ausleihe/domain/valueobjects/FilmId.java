package de.verleihsystem.ausleihe.domain.valueobjects;

public record FilmId(long wert) {
    public FilmId {
        if (wert <= 0) {
            throw new IllegalArgumentException("FilmId muss größer als 0 sein");
        }
    }
}
