package com.worldappli.reservation_billet.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.worldappli.reservation_billet.model.Compagnie;
import com.worldappli.reservation_billet.model.Utilisateur;
import com.worldappli.reservation_billet.repository.CompagnieRepository;
import com.worldappli.reservation_billet.repository.UtilisateurRepository;
import com.worldappli.reservation_billet.security.JwtService;
import com.worldappli.reservation_billet.tdo.CompagnieDTO;
import com.worldappli.reservation_billet.tdo.LoginRequest;

import org.springframework.security.crypto.password.PasswordEncoder;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UtilisateurRepository utilisateurRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    
    private final CompagnieRepository compagnieRepository;


    public AuthController(UtilisateurRepository utilisateurRepository, JwtService jwtService,
			PasswordEncoder passwordEncoder, CompagnieRepository compagnieRepository) {
		super();
		this.utilisateurRepository = utilisateurRepository;
		this.jwtService = jwtService;
		this.passwordEncoder = passwordEncoder;
		this.compagnieRepository = compagnieRepository;
	}


	@PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        // Chercher l'utilisateur par email
        Utilisateur utilisateur = utilisateurRepository.findByEmail(loginRequest.getEmail())
                .orElse(null);
        System.out.println("LoginRequest: " + loginRequest.getEmail() + " / " + loginRequest.getPassword());

        // Vérification existence + mot de passe
        if (utilisateur == null || 
            !passwordEncoder.matches(loginRequest.getPassword(), utilisateur.getMotDePasse())) {
            return ResponseEntity.status(401).body("Email ou mot de passe invalide");
        }
        
        // Générer le token JWT
        String token = jwtService.generateToken(utilisateur.getEmail());

        // Retourner le token dans un objet JSON
        return ResponseEntity.ok(new JwtResponse(token));
    }

    // Classe interne pour la réponse JSON
    public record JwtResponse(String token) {}
    
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(Authentication authentication) {
        String email = authentication.getName(); // récupéré depuis le token
        Utilisateur user = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // retourne un DTO pour éviter de renvoyer le mot de passe
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("id", user.getId());
        userInfo.put("nom", user.getNom());
        userInfo.put("prenom", user.getPrenom());
        userInfo.put("email", user.getEmail());
        userInfo.put("role", user.getRole());
        userInfo.put("statut", user.getStatut());

        return ResponseEntity.ok(userInfo);
    }
    
    
    // l'authentification des compagnies
    
    @PostMapping("/c/login")
    public ResponseEntity<?> loginC(@RequestBody LoginRequest loginRequest) {
        // Chercher la compagnie par email
        Compagnie compagnie = compagnieRepository.findByEmail(loginRequest.getEmail())
                .orElse(null);
        System.out.println("LoginRequest: " + loginRequest.getEmail() + " / " + loginRequest.getPassword());

        // Vérification existence + mot de passe
        if (compagnie == null || 
            !passwordEncoder.matches(loginRequest.getPassword(), compagnie.getMotDePasse())) {
            return ResponseEntity.status(401).body("Email ou mot de passe invalide");
        }
        
        // Générer le token JWT
        String token = jwtService.generateToken(compagnie.getEmail());

        // Retourner le token dans un objet JSON
        return ResponseEntity.ok(new JwtResponse(token));
    }
    
    @GetMapping("/c/me")
    public ResponseEntity<?> getCurrentUserC(Authentication authentication) {
        String email = authentication.getName(); // récupéré depuis le token
        Compagnie user = compagnieRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // retourne un DTO pour éviter de renvoyer le mot de passe
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("id", user.getId());
        userInfo.put("nom", user.getNom());
        userInfo.put("email", user.getEmail());
        userInfo.put("statut", user.getStatut());

        return ResponseEntity.ok(userInfo);
    }
    

}