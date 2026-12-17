package de.verleihsystem.film.domain;

public record Regisseur(String wert) {
    public Regisseur {
        if (wert == null || wert.isBlank()) {
            throw new IllegalArgumentException("Regisseur fehlt");
        }

        if (wert.length() > 255) {
            throw new IllegalArgumentException("Regisseur darf maximal 255 Zeichen lang sein");
        }
    }
}
