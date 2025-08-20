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

import com.worldappli.reservation_billet.service.BilletService;
import com.worldappli.reservation_billet.tdo.BilletDTO;

@RestController
@RequestMapping("/api/billet")
public class BilletController {
	
	private final BilletService billetService;

    public BilletController(BilletService billetService) {
        this.billetService = billetService;
    }

    @GetMapping
    public List<BilletDTO> getAll() {
        return billetService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BilletDTO> getById(@PathVariable Long id) {
        BilletDTO dto = billetService.getById(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public BilletDTO create(@RequestBody BilletDTO dto) {
        return billetService.save(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BilletDTO> update(@PathVariable Long id, @RequestBody BilletDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(billetService.save(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        billetService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
