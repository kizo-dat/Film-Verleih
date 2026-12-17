package de.verleihsystem.ausleihe.domain.aggregates;

import java.time.LocalDate;
import java.util.Objects;

import de.verleihsystem.ausleihe.domain.valueobjects.AusleiheId;
import de.verleihsystem.ausleihe.domain.valueobjects.FilmId;
import de.verleihsystem.ausleihe.domain.valueobjects.NutzerId;

public class Ausleihe {
    private static final int LEIHFRIST_IN_TAGEN = 14;
    
    private final AusleiheId ausleiheId;
    private final FilmId filmId;
    private final NutzerId nutzerId;
    private final LocalDate ausgeliehenAm;
    private final LocalDate faelligAm;

    public Ausleihe(AusleiheId ausleiheId, FilmId filmId, NutzerId nutzerId, LocalDate ausgeliehenAm, LocalDate faelligAm) {
        this.ausleiheId = Objects.requireNonNull(ausleiheId, "AusleiheId fehlt");
        this.filmId = Objects.requireNonNull(filmId, "FilmId fehlt");
        this.nutzerId = Objects.requireNonNull(nutzerId, "NutzerId fehlt");
        this.ausgeliehenAm = Objects.requireNonNull(ausgeliehenAm, "Datum der Ausleihe fehlt");
        this.faelligAm = Objects.requireNonNull(faelligAm, "Fälligkeitsdatum fehlt");
    }

    public static Ausleihe starten(FilmId filmId, NutzerId nutzerId, LocalDate heute) {
        return new Ausleihe(AusleiheId.neu(), filmId, nutzerId,
                heute, heute.plusDays(LEIHFRIST_IN_TAGEN));
    }

    public AusleiheId getAusleiheId() {
        return ausleiheId;
    }

    public FilmId getFilmId() {
        return filmId;
    }

    public NutzerId getNutzerId() {
        return nutzerId;
    }

    public LocalDate getAusgeliehenAm() {
        return ausgeliehenAm;
    }

    public LocalDate getFaelligAm() {
        return faelligAm;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof Ausleihe other && ausleiheId.equals(other.ausleiheId);
    }

    @Override
    public int hashCode() {
        return ausleiheId.hashCode();
    }
}
