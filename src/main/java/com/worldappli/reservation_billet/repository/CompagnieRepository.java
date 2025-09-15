package com.worldappli.reservation_billet.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.worldappli.reservation_billet.model.Compagnie;
import com.worldappli.reservation_billet.model.Utilisateur;
import com.worldappli.reservation_billet.tdo.CompagnieDTO;

public interface CompagnieRepository extends JpaRepository<Compagnie, Long>{
	Optional<Compagnie> findByEmail(String email);
	Compagnie findByVerificationToken(String token);
}
