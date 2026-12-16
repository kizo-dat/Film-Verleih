package de.verleihsystem.film.adapter.out.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "film")
class FilmJpaEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titel;
    private String genre;
    private int erscheinungsjahr;
    private String regisseur;
    private int fsk;

    protected FilmJpaEntity() {
    }

    public Long getId() { return id; }
    public String getTitel() { return titel; }
    public String getGenre() { return genre; }
    public int getErscheinungsjahr() { return erscheinungsjahr; }
    public String getRegisseur() { return regisseur; }
    public int getFsk() { return fsk; }
}
