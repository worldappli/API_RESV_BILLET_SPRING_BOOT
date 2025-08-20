package com.worldappli.reservation_billet.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.worldappli.reservation_billet.model.Trajet;
import com.worldappli.reservation_billet.service.TrajetService;
import com.worldappli.reservation_billet.tdo.TrajetDTO;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/trajet")
@CrossOrigin(origins = "http://localhost:5173")
public class TrajetController {
	
	@Autowired
	private TrajetService trajetService;
	
	@PostMapping
	public ResponseEntity<Trajet> ajouterTrajet(@RequestBody TrajetDTO trajet) {
		//TODO: process POST request
		Trajet saved = trajetService.creerTrajet(trajet);
		
		
		//return ResponseEntity.ok(saved);
		return new ResponseEntity<>(saved, HttpStatus.CREATED);
	}
	
	
	@GetMapping
    public List<Trajet> listerTrajets() {
        return trajetService.getAllTrajets();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trajet> getTrajet(@PathVariable Long id) {
        return trajetService.getTrajetById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
//    @GetMapping("/{id}")
//    public ResponseEntity<Optional<Trajet>> getById(@PathVariable Long id) {
//        Optional<Trajet> dto = trajetService.getTrajetById(id);
//        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerTrajet(@PathVariable Long id) {
    	trajetService.supprimerTrajet(id);
        return ResponseEntity.ok().build();
    }
	

}
