package de.verleihsystem.film.domain.valueobjects;

public record Genre(String wert) {
    public Genre {
        if (wert == null || wert.isBlank()) {
            throw new IllegalArgumentException("Genre fehlt");
        }

        if (wert.length() > 100) {
            throw new IllegalArgumentException("Genre darf maximal 100 Zeichen lang sein");
        }
    }
}
