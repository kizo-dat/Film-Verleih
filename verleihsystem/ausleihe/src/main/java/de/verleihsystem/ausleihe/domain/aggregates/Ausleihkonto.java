package de.verleihsystem.ausleihe.domain.aggregates;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import de.verleihsystem.ausleihe.domain.exceptions.FilmBereitsAusgeliehenException;
import de.verleihsystem.ausleihe.domain.valueobjects.FilmId;
import de.verleihsystem.ausleihe.domain.valueobjects.NutzerId;

public class Ausleihkonto {
    private final NutzerId nutzerId;
    private final List<Ausleihe> offeneAusleihen;

    public Ausleihkonto(NutzerId nutzerId, List<Ausleihe> offeneAusleihen) {
        this.nutzerId = Objects.requireNonNull(nutzerId, "nutzerId fehlt");
        this.offeneAusleihen = new ArrayList<>(offeneAusleihen);
    }

    public Ausleihe starteAusleihe(FilmId filmId, LocalDate heute) {
        if (istFilmBereitsAusgeliehen(filmId)) {
            throw new FilmBereitsAusgeliehenException(filmId);
        }
        Ausleihe neueAusleihe = Ausleihe.starten(filmId, nutzerId, heute);
        offeneAusleihen.add(neueAusleihe);
        return neueAusleihe;    
    }

    private boolean istFilmBereitsAusgeliehen(FilmId filmId) {
        return offeneAusleihen.stream()
                .anyMatch(ausleihe -> ausleihe.getFilmId().equals(filmId));
    }

    public NutzerId getNutzerId() {
        return nutzerId;
    }

    public List<Ausleihe> getOffeneAusleihen() {
        return List.copyOf(offeneAusleihen);
    }
    
}
