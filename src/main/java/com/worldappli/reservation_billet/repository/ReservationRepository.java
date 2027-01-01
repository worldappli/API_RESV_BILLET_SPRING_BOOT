package com.worldappli.reservation_billet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.worldappli.reservation_billet.model.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUtilisateurId(Long utilisateurId);

    List<Reservation> findByHoraireTrajetTransportCompagnieId(Long compagnieId);
}
