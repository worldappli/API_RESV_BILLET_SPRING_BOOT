package com.worldappli.reservation_billet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.worldappli.reservation_billet.model.Paiement;

public interface PaiementRepository extends JpaRepository<Paiement, Long>{

}
