package de.verleihsystem.ausleihe.domain.valueobjects;

public record NutzerId(long wert) {
    public NutzerId {
        if (wert <= 0) {
            throw new IllegalArgumentException("NutzerId muss größer als 0 sein");
        }
    }
}
