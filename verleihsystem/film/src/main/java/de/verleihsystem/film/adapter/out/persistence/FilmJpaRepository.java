package de.verleihsystem.film.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

interface FilmJpaRepository extends JpaRepository<FilmJpaEntity, Long> {
}
