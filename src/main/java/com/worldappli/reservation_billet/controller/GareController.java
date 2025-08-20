package com.worldappli.reservation_billet.controller;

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

import com.worldappli.reservation_billet.model.Gare;
import com.worldappli.reservation_billet.service.GareService;

@RestController
@RequestMapping("/api/gare")
public class GareController {
	
	@Autowired
	private GareService gareService;
	
	@PostMapping
    public ResponseEntity<Gare> ajoutergare(@RequestBody Gare gare) {
        Gare saved = gareService.creerGare(gare);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public List<Gare> listergares() {
        return gareService.getAllGares();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Gare> getgare(@PathVariable Long id) {
        return gareService.getGareById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimergare(@PathVariable Long id) {
    	gareService.supprimerGare(id);
        return ResponseEntity.ok().build();
    }

}
