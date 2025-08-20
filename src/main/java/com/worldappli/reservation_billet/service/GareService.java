package com.worldappli.reservation_billet.service;
import com.worldappli.reservation_billet.repository.TransportRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.worldappli.reservation_billet.model.Gare;
import com.worldappli.reservation_billet.repository.GareRepository;

@Service
public class GareService {

    @Autowired
	private GareRepository gareRepository;

    GareService(TransportRepository transportRepository) {
    }
	
	public Gare creerGare(Gare gare) {
        return gareRepository.save(gare);
    }

    public List<Gare> getAllGares() {
        return gareRepository.findAll();
    }

    public Optional<Gare> getGareById(Long id) {
        return gareRepository.findById(id);
    }

    public void supprimerGare(Long id) {
    	gareRepository.deleteById(id);
    }

}
