package de.verleihsystem.film.domain;

public record Erscheinungsjahr(int wert) {
    public Erscheinungsjahr {
        if (wert < 1888 || wert > 2100) {
            throw new IllegalArgumentException("Ungültiges Erscheinungsjahr: " + wert);
        }
    }
}
