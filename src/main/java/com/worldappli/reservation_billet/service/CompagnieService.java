package com.worldappli.reservation_billet.service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.worldappli.reservation_billet.model.Compagnie;
import com.worldappli.reservation_billet.repository.CompagnieRepository;
import com.worldappli.reservation_billet.tdo.CompagnieDTO;

@Service
public class CompagnieService {

	@Autowired
    private final EmailService emailService;

	@Autowired
	private CompagnieRepository compagnieRepository;
	
	public CompagnieService(EmailService emailService) {
        this.emailService = emailService;
        // TODO Auto-generated constructor stub
    }
	 public Compagnie creerCompagnie(CompagnieDTO dto) {
		 Compagnie compagnie = new Compagnie();
		 
	       // dto.setDateCreation(new Timestamp(System.currentTimeMillis()));
		 

			// hashed password
			BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
			String hashed = encoder.encode(dto.getMotDePasse());
			System.out.println(hashed);
			compagnie.setMotDePasse(hashed);

			//generation du token & verification
			compagnie.setStatut("desactivé");
			String token = UUID.randomUUID().toString();
			compagnie.setVerificationToken(token);
	        
	        compagnie.setNom(dto.getNom());
	        compagnie.setAdresse(dto.getAdresse());
	        compagnie.setEmail(dto.getEmail());
	       // compagnie.setMotDePasse(hashed);
	        compagnie.setTelephone(dto.getTelephone());
	        //compagnie.setStatut(dto.getStatut());
	        compagnie.setDateCreation(Timestamp.from(Instant.now()));
	        compagnieRepository.save(compagnie);
	        emailService.sendVerificationEmailComp(compagnie.getEmail(), token);
	        return compagnie;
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
