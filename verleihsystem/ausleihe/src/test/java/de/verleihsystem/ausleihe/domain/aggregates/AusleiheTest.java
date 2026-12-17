package de.verleihsystem.ausleihe.domain.aggregates;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import de.verleihsystem.ausleihe.domain.valueobjects.AusleiheId;
import de.verleihsystem.ausleihe.domain.valueobjects.FilmId;
import de.verleihsystem.ausleihe.domain.valueobjects.NutzerId;

public class AusleiheTest {
    
    private static final FilmId TEST_FILM_ID = new FilmId(1);
    private static final FilmId TEST_FILM_ID_2 = new FilmId(2);
    private static final NutzerId NUTZER = new NutzerId(1);
    private static final LocalDate TEST_DATE = LocalDate.of(2012, 12, 20);

    @Test
    void ausleiheIstNachFristFaellig() {
        Ausleihe ausleihe = Ausleihe.starten(TEST_FILM_ID, NUTZER, TEST_DATE);

        assertEquals(TEST_DATE, ausleihe.getAusgeliehenAm());
        assertEquals(TEST_DATE.plusDays(14), ausleihe.getFaelligAm());
    }

    @Test
    void ausleihenMitGleicherIdSindGleich() {
        AusleiheId ausleiheId = AusleiheId.neu();
        Ausleihe ausleihe1 = new Ausleihe(ausleiheId, TEST_FILM_ID, NUTZER, TEST_DATE, TEST_DATE.plusDays(14));
        Ausleihe ausleihe2 = new Ausleihe(ausleiheId, TEST_FILM_ID_2, NUTZER, TEST_DATE, TEST_DATE.plusDays(14));

        assertEquals(ausleihe1, ausleihe2);
    }

    @Test
    void jedeNeueAusleiheIstEigenstaendig() {
        Ausleihe erste = Ausleihe.starten(TEST_FILM_ID, NUTZER, TEST_DATE);
        Ausleihe zweite = Ausleihe.starten(TEST_FILM_ID, NUTZER, TEST_DATE);

        assertNotEquals(erste, zweite);
    }
}
