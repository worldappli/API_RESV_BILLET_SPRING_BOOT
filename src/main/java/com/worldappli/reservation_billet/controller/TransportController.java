package com.worldappli.reservation_billet.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.worldappli.reservation_billet.model.Transport;
import com.worldappli.reservation_billet.service.TransportService;


@RestController
@RequestMapping("/api/transport")
public class TransportController {

	@Autowired
	private TransportService transportService;

	@PostMapping
	public ResponseEntity<Transport>  creerTransport(@RequestBody Transport transport) {
		System.out.println("POST reçu: " + transport);
		Transport saved = transportService.save(transport);
		//return ResponseEntity.ok(saved);
		return new ResponseEntity<>(saved, HttpStatus.CREATED);
	}

	@GetMapping
	public List<Transport> listerTransport() {
		return transportService.getAllTransports();
	}


	@GetMapping("/{id}")
	public ResponseEntity<Transport> gettransport(@PathVariable Long id) {
		return  transportService.getTransportById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> supprimerTransport(@PathVariable Long id){
		transportService.supprimerTransport(id);
		return ResponseEntity.ok().build();
	}

}
