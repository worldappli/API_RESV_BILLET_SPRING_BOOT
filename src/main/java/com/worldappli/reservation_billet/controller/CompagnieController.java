package com.worldappli.reservation_billet.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.worldappli.reservation_billet.model.Compagnie;
import com.worldappli.reservation_billet.repository.CompagnieRepository;
import com.worldappli.reservation_billet.service.CompagnieService;
import com.worldappli.reservation_billet.tdo.CompagnieDTO;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/compagnie")
public class CompagnieController {
	
	@Autowired
	private CompagnieService compagnieService;
	
	@Autowired
	private CompagnieRepository compagnieRepository;
	
	@PostMapping
	public ResponseEntity<Compagnie> ajouterCompagnie(@RequestBody CompagnieDTO dto) {
		Compagnie saved = compagnieService.creerCompagnie(dto);
		return ResponseEntity.ok(saved);
	}
	
	@GetMapping
	public List<Compagnie> listerCompagnies() {
		return  compagnieService.getAllCompagnies();
	}
	
	
//	@GetMapping("/transport/{id}")
//	public ResponseEntity<Compagnie> getCompagnie(@PathVariable Long id) {
//		return compagnieService.getCompagnieById(id)
//				.map(ResponseEntity::ok)
//				.orElse(ResponseEntity.notFound().build());
//	}
	
	@GetMapping("/{id}")
    public ResponseEntity<Compagnie> getTransportCompagnie(@PathVariable Long id) {
        Optional<Compagnie> compagnie = compagnieRepository.findById(id);
        return compagnie.map(ResponseEntity::ok)
                        .orElseGet(() -> ResponseEntity.notFound().build());
    }
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> supprimerCompagnie(@PathVariable Long id) {
		compagnieService.supprimerCompagnie(id);
	        return ResponseEntity.ok().build();
	    }

}
