package de.verleihsystem.film.domain.aggregates;

import java.util.Objects;

import de.verleihsystem.film.domain.valueobjects.Erscheinungsjahr;
import de.verleihsystem.film.domain.valueobjects.FilmId;
import de.verleihsystem.film.domain.valueobjects.Fsk;
import de.verleihsystem.film.domain.valueobjects.Genre;
import de.verleihsystem.film.domain.valueobjects.Regisseur;
import de.verleihsystem.film.domain.valueobjects.Titel;

public class Film {
    private final FilmId id;
    private final Titel titel;
    private final Genre genre;
    private final Erscheinungsjahr erscheinungsjahr;
    private final Regisseur regisseur;
    private final Fsk fsk;

    public Film(FilmId id, Titel titel, Genre genre, Erscheinungsjahr erscheinungsjahr, Regisseur regisseur, Fsk fsk) {
        this.id = Objects.requireNonNull(id, "id fehlt");
        this.titel = Objects.requireNonNull(titel, "titel fehlt");
        this.genre = Objects.requireNonNull(genre, "genre fehlt");
        this.erscheinungsjahr = Objects.requireNonNull(erscheinungsjahr, "erscheinungsjahr fehlt");
        this.regisseur = Objects.requireNonNull(regisseur, "regisseur fehlt");
        this.fsk = Objects.requireNonNull(fsk, "fsk fehlt");
    }

    public FilmId getId() {
        return id;
    }

    public Titel getTitel() {
        return titel;
    }

    public Genre getGenre() {
        return genre;
    }

    public Erscheinungsjahr getErscheinungsjahr() {
        return erscheinungsjahr;
    }

    public Regisseur getRegisseur() {
        return regisseur;
    }

    public Fsk getFsk() {
        return fsk;
    }

    public boolean istFreigegebenFuer(int alter) {
        return fsk.istFreigegebenFuer(alter);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof Film other && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}