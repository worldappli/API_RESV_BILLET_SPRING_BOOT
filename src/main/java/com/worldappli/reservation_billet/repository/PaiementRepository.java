package com.worldappli.reservation_billet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.worldappli.reservation_billet.model.Paiement;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {

    List<Paiement> findByReservationUtilisateurId(Long utilisateurId);

    List<Paiement> findByReservationHoraireTrajetTransportCompagnieId(Long compagnieId);
}
