package com.worldappli.reservation_billet.service;

import com.worldappli.reservation_billet.security.ControleAcces;
import com.worldappli.reservation_billet.tdo.InscriptionUtilisateurDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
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
    private final ControleAcces acces;

	@Autowired
	private UtilisateurRepository utilisateurRepository;

    UtilisateurService(EmailService emailService, ControleAcces acces) {
        this.emailService = emailService;
        this.acces = acces;
    }

	public Utilisateur creerUtilisateur(InscriptionUtilisateurDTO dto) {
		if (dto.email() == null || dto.email().isBlank() || dto.motDePasse() == null || dto.motDePasse().isBlank()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email et mot de passe obligatoires");
		}
		if (utilisateurRepository.findByEmail(dto.email()).isPresent()) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Cet email est déjà utilisé");
		}
		Utilisateur utilisateur = new Utilisateur();
		utilisateur.setNom(dto.nom());
		utilisateur.setPrenom(dto.prenom());
		utilisateur.setEmail(dto.email());
		utilisateur.setTelephone(dto.telephone());
		utilisateur.setAdresse(dto.adresse());
		utilisateur.setRole("Client");

		// hashed password
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String hashed = encoder.encode(dto.motDePasse());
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
		acces.exigerUtilisateurOuAdmin(id);
		return utilisateurRepository.findById(id);
	}

	public void supprimerUtilisateur(Long id) {
		acces.exigerUtilisateurOuAdmin(id);
		utilisateurRepository.deleteById(id);
	}


}
