package com.worldappli.reservation_billet.service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.worldappli.reservation_billet.model.Compagnie;
import com.worldappli.reservation_billet.repository.CompagnieRepository;
import com.worldappli.reservation_billet.tdo.CompagnieDTO;

@Service
public class CompagnieService {

	@Autowired
	private CompagnieRepository compagnieRepository;
	
	public CompagnieService() {
		// TODO Auto-generated constructor stub
	}
	 public Compagnie creerCompagnie(CompagnieDTO dto) {
		 Compagnie compagnie = new Compagnie();
		 
	       // dto.setDateCreation(new Timestamp(System.currentTimeMillis()));
	        
	        compagnie.setNom(dto.getNom());
	        compagnie.setAdresse(dto.getAdresse());
	        compagnie.setEmail(dto.getEmail());
	        compagnie.setMotDePasse(dto.getMotDePasse());
	        compagnie.setTelephone(dto.getTelephone());
	        compagnie.setStatut(dto.getStatut());
	        compagnie.setDateCreation(Timestamp.from(Instant.now()));
	        return compagnieRepository.save(compagnie);
	    }

	    public List<Compagnie> getAllCompagnies() {
	        return compagnieRepository.findAll();
	    }

	    public Optional<Compagnie> getCompagnieById(Long id) {
	        return compagnieRepository.findById(id);
	    }

	    public void supprimerCompagnie(Long id) {
	    	compagnieRepository.deleteById(id);
	    }


}
