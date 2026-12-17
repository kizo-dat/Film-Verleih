package de.verleihsystem.ausleihe.domain.exceptions;

import de.verleihsystem.ausleihe.domain.valueobjects.FilmId;

public class FilmBereitsAusgeliehenException extends RuntimeException {
    public FilmBereitsAusgeliehenException(FilmId filmId) {
        super("Film " + filmId.wert() + " bereits ausgeliehen");
    }
}
