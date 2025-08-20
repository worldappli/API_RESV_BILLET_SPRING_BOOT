package com.worldappli.reservation_billet.service;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.worldappli.reservation_billet.model.Utilisateur;
import com.worldappli.reservation_billet.repository.UtilisateurRepository;



@Service
public class UtilisateurService {
	
	@Autowired
	private UtilisateurRepository utilisateurRepository;
	
	 public Utilisateur creerUtilisateur(Utilisateur utilisateur) {
	        utilisateur.setDateInscription(new Timestamp(System.currentTimeMillis()));
	        return utilisateurRepository.save(utilisateur);
	    }

	    public List<Utilisateur> getAllUtilisateurs() {
	        return utilisateurRepository.findAll();
	    }

	    public Optional<Utilisateur> getUtilisateurById(Long id) {
	        return utilisateurRepository.findById(id);
	    }

	    public void supprimerUtilisateur(Long id) {
	        utilisateurRepository.deleteById(id);
	    }


}
