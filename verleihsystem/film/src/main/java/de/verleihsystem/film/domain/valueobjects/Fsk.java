package de.verleihsystem.film.domain.valueobjects;

import java.util.Set;

public record Fsk(int wert) {
    private static final Set<Integer> ALTERSGRENZEN = Set.of(0, 6, 12, 16, 18);

    public Fsk {
        if (!ALTERSGRENZEN.contains(wert)) {
            throw new IllegalArgumentException("Ungültige FSK: " + wert);
        }
    }

    public boolean istFreigegebenFuer(int alter) {
        return alter >= wert;
    }
}
