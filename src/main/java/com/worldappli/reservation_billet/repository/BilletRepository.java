package com.worldappli.reservation_billet.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.worldappli.reservation_billet.model.Billet;

public interface BilletRepository extends JpaRepository<Billet, Long> {

    List<Billet> findByReservationUtilisateurId(Long utilisateurId);

    List<Billet> findByReservationHoraireTrajetTransportCompagnieId(Long compagnieId);

    Optional<Billet> findFirstByReservationIdOrderById(Long reservationId);
}
