package de.verleihsystem.ausleihe.domain.valueobjects;

import java.util.Objects;
import java.util.UUID;

public record AusleiheId(UUID wert) {
    public AusleiheId {
        Objects.requireNonNull(wert, "AusleiheId fehlt");
    }

    public static AusleiheId neu() {
        return new AusleiheId(UUID.randomUUID());
    }
}
