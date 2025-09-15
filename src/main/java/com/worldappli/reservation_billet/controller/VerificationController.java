package com.worldappli.reservation_billet.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.worldappli.reservation_billet.model.Compagnie;
import com.worldappli.reservation_billet.model.Utilisateur;
import com.worldappli.reservation_billet.repository.CompagnieRepository;
import com.worldappli.reservation_billet.repository.UtilisateurRepository;
import com.worldappli.reservation_billet.service.EmailService;

@RestController
@RequestMapping("/api")
public class VerificationController {
    @Autowired
    private UtilisateurRepository utilisateurRepository;
    
    @Autowired
    private CompagnieRepository compagnieRepository;
    
    @Autowired
    private EmailService emailService;


    @GetMapping("/verification")
    public ResponseEntity<String> verifyUser(@RequestParam String token) {
        Utilisateur user = utilisateurRepository.findByVerificationToken(token);
        if (user == null) {
            return ResponseEntity.badRequest().body("Token invalide");
        }
        user.setStatut("Actif");
        user.setVerificationToken(null); // Token utilisé, on l'efface
        utilisateurRepository.save(user);
        return ResponseEntity.ok("Compte activé !");
    }
    
    @GetMapping("/c/verification")
    public ResponseEntity<String> verifyComp(@RequestParam String token) {
        Compagnie user = compagnieRepository.findByVerificationToken(token);
        if (user == null) {
            return ResponseEntity.badRequest().body("Token invalide");
        }
        user.setStatut("Actif");
        user.setVerificationToken(null); // Token utilisé, on l'efface
        compagnieRepository.save(user);
        return ResponseEntity.ok("Compte activé !");
    }
    
    
    @GetMapping("/test-mail")
    public ResponseEntity<String> testMail() {
        try {
            emailService.sendVerificationEmail("rubenkloutse@gmail.com", "test-token");
            return ResponseEntity.ok("Mail envoyé !");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur d'envoi : " + e.getMessage());
        }
    }
}