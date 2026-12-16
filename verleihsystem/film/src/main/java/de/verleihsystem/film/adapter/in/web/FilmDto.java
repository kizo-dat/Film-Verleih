package de.verleihsystem.film.adapter.in.web;

record FilmDto(Long id, String titel, String genre, int erscheinungsjahr, String regisseur, int fsk) {}
