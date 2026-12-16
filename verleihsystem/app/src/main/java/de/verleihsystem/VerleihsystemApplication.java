package de.verleihsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Liegt bewusst im Wurzelpaket, damit Spring auch die Fachmodule nutzer, film und ausleihe findet. */
@SpringBootApplication
public class VerleihsystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(VerleihsystemApplication.class, args);
    }
}
