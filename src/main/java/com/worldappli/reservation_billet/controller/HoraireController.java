package com.worldappli.reservation_billet.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.worldappli.reservation_billet.service.HoraireService;
import com.worldappli.reservation_billet.tdo.HoraireDTO;

@RestController
@RequestMapping("/api/horaire")
public class HoraireController {
	
	 private final HoraireService horaireService;

	    public HoraireController(HoraireService horaireService) {
	        this.horaireService = horaireService;
	    }

	    @GetMapping
	    public List<HoraireDTO> getAll() {
	        return horaireService.getAll();
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<HoraireDTO> getById(@PathVariable Long id) {
	        HoraireDTO dto = horaireService.getById(id);
	        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
	    }

	    @PostMapping
	    public HoraireDTO create(@RequestBody HoraireDTO dto) {
	        return horaireService.save(dto);
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<HoraireDTO> update(@PathVariable Long id, @RequestBody HoraireDTO dto) {
	        dto.setId(id);
	        return ResponseEntity.ok(horaireService.save(dto));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> delete(@PathVariable Long id) {
	        horaireService.delete(id);
	        return ResponseEntity.noContent().build();
	    }

}
