package de.verleihsystem.film.domain.valueobjects;

public record Titel(String wert) {
    public Titel {
        if (wert == null || wert.isBlank()) {
            throw new IllegalArgumentException("Titel fehlt");
        }

        if (wert.length() > 255) {
            throw new IllegalArgumentException("Titel darf maximal 255 Zeichen lang sein");
        }
    }
}
