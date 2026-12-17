package de.verleihsystem.ausleihe.domain.aggregates;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

import de.verleihsystem.ausleihe.domain.exceptions.FilmBereitsAusgeliehenException;
import de.verleihsystem.ausleihe.domain.valueobjects.FilmId;
import de.verleihsystem.ausleihe.domain.valueobjects.NutzerId;

public class AusleihkontoTest {

    private static final FilmId TEST_FILM_ID = new FilmId(1);
    private static final FilmId TEST_FILM_ID_2 = new FilmId(2);
    private static final NutzerId NUTZER = new NutzerId(1);
    private static final LocalDate TEST_DATE = LocalDate.of(2012, 12, 20);

    @Test
    void neueAusleiheWirdImKontoGespeichert() {
        Ausleihkonto ausleihkonto = new Ausleihkonto(NUTZER, List.of());
        
        Ausleihe ausleihe = ausleihkonto.starteAusleihe(TEST_FILM_ID, TEST_DATE);

        assertEquals(NUTZER, ausleihe.getNutzerId());
        assertEquals(TEST_FILM_ID, ausleihe.getFilmId());
        assertEquals(TEST_DATE, ausleihe.getAusgeliehenAm());
        assertEquals(List.of(ausleihe), ausleihkonto.getOffeneAusleihen());
    }

    @Test
    void mehrereFilmeKoennenAusgeliehenWerden() {
        Ausleihkonto konto = new Ausleihkonto(NUTZER, List.of());

        Ausleihe ersterFilm = konto.starteAusleihe(TEST_FILM_ID, TEST_DATE);
        Ausleihe zweiterFilm = konto.starteAusleihe(TEST_FILM_ID_2, TEST_DATE);

        assertEquals(List.of(ersterFilm, zweiterFilm), konto.getOffeneAusleihen());
    }

    @Test
    void derselbeFilmKannNichtZweimalAusgeliehenWerden() {
        Ausleihe offene = Ausleihe.starten(TEST_FILM_ID, NUTZER, TEST_DATE.minusDays(3));
        Ausleihkonto konto = new Ausleihkonto(NUTZER, List.of(offene));

        assertThrows(FilmBereitsAusgeliehenException.class,
                () -> konto.starteAusleihe(TEST_FILM_ID, TEST_DATE));
        assertEquals(List.of(offene), konto.getOffeneAusleihen());
    }

    @Test
    void offeneAusleihenSindVonAussenNichtAenderbar() {
        Ausleihkonto konto = new Ausleihkonto(NUTZER, List.of());
        Ausleihe fremde = Ausleihe.starten(TEST_FILM_ID, NUTZER, TEST_DATE);

        assertThrows(UnsupportedOperationException.class,
                () -> konto.getOffeneAusleihen().add(fremde));
    }
}
