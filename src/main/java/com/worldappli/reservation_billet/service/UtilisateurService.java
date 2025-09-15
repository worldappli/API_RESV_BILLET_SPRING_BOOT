package com.worldappli.reservation_billet.service;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.worldappli.reservation_billet.model.Utilisateur;
import com.worldappli.reservation_billet.repository.UtilisateurRepository;



@Service
public class UtilisateurService {

    private final EmailService emailService;

	@Autowired
	private UtilisateurRepository utilisateurRepository;

    UtilisateurService(EmailService emailService) {
        this.emailService = emailService;
    }

	public Utilisateur creerUtilisateur(Utilisateur utilisateur) {

		// hashed password
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String hashed = encoder.encode(utilisateur.getMotDePasse());
		System.out.println(hashed);
		utilisateur.setMotDePasse(hashed);

		//generation du token et verification
		utilisateur.setStatut("desactivé");
		String token = UUID.randomUUID().toString();
		utilisateur.setVerificationToken(token);

		// injection current date
		utilisateur.setDateInscription(new Timestamp(System.currentTimeMillis()));

		 utilisateurRepository.save(utilisateur);

		// verification mail
		emailService.sendVerificationEmail(utilisateur.getEmail(), token);
		
		return utilisateur;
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
