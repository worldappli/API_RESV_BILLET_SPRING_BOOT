package com.worldappli.reservation_billet.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.worldappli.reservation_billet.model.Horaire;

public interface HoraireRepository extends JpaRepository<Horaire, Long> {

    /** Nombre de sièges, en bloquant l'horaire jusqu'à la fin de la transaction : deux réservations ne prennent pas le même siège. */
    @Query(value = "select nombre_place from horaire where id = :id for update", nativeQuery = true)
    Optional<Integer> verrouillerPlaces(Long id);
}
