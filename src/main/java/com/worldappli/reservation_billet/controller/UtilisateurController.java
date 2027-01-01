package com.worldappli.reservation_billet.controller;

import com.worldappli.reservation_billet.tdo.InscriptionUtilisateurDTO;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.worldappli.reservation_billet.model.Utilisateur;
import com.worldappli.reservation_billet.service.UtilisateurService;


@RestController
@RequestMapping("/api/utilisateur")
public class UtilisateurController {

	@Autowired
	private UtilisateurService utilisateurService;
	
	  @PostMapping
	    public ResponseEntity<Utilisateur> ajouterUtilisateur(@RequestBody InscriptionUtilisateurDTO inscription) {
		  
	        Utilisateur saved = utilisateurService.creerUtilisateur(inscription);
	        return ResponseEntity.ok(saved);
	    }

	    @GetMapping
	    public List<Utilisateur> listerUtilisateurs() {
	        return utilisateurService.getAllUtilisateurs();
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Utilisateur> getUtilisateur(@PathVariable Long id) {
	        return utilisateurService.getUtilisateurById(id)
	                .map(ResponseEntity::ok)
	                .orElse(ResponseEntity.notFound().build());
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<?> supprimerUtilisateur(@PathVariable Long id) {
	        utilisateurService.supprimerUtilisateur(id);
	        return ResponseEntity.ok().build();
	    }

}
