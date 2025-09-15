package com.worldappli.reservation_billet.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.worldappli.reservation_billet.model.Utilisateur;



public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long>{
	Optional<Utilisateur> findByEmail(String email);
	Utilisateur findByVerificationToken(String token);
}
