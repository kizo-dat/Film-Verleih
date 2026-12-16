package de.verleihsystem.film.domain;

import java.util.Objects;

public class Film {
    private final Long id;
    private String titel;
    private String genre;
    private int erscheinungsjahr;
    private String regisseur;
    private int fsk;

    public Film(Long id, String titel, String genre, int erscheinungsjahr, String regisseur, int fsk) {
        this.id = Objects.requireNonNull(id, "id fehlt");
        this.titel = titel;
        this.genre = genre;
        this.erscheinungsjahr = erscheinungsjahr;
        this.regisseur = regisseur;
        this.fsk = fsk;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public String getTitel() {
        return titel;
    }

    public void setTitel(String titel) {
        this.titel = titel;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getErscheinungsjahr() {
        return erscheinungsjahr;
    }

    public void setErscheinungsjahr(int erscheinungsjahr) {
        this.erscheinungsjahr = erscheinungsjahr;
    }

    public String getRegisseur() {
        return regisseur;
    }

    public void setRegisseur(String regisseur) {
        this.regisseur = regisseur;
    }

    public int getFsk() {
        return fsk;
    }

    public void setFsk(int fsk) {
        this.fsk = fsk;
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