package com.worldappli.reservation_billet.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.worldappli.reservation_billet.model.Gare;
import com.worldappli.reservation_billet.model.Trajet;
import com.worldappli.reservation_billet.model.Transport;
import com.worldappli.reservation_billet.repository.GareRepository;
import com.worldappli.reservation_billet.repository.TrajetRepository;
import com.worldappli.reservation_billet.repository.TransportRepository;
import com.worldappli.reservation_billet.tdo.TrajetDTO;

@Service
public class TrajetService {
	
	@Autowired
	private TrajetRepository trajetRepository;
	@Autowired
	private TransportRepository transportRepository;
	@Autowired
	private GareRepository gareRepository;
	
	public Trajet creerTrajet(TrajetDTO dto) {
		
		 Transport transport = transportRepository.findById(dto.getTransportId()).orElseThrow();
		    Gare depart = gareRepository.findById(dto.getGareDepartId()).orElseThrow();
		    Gare arrivee = gareRepository.findById(dto.getGareArriveeId()).orElseThrow();

		    Trajet trajet = new Trajet();
		    trajet.setTransport(transport);
		    trajet.setGare_depart(depart);
		    trajet.setGare_arrivee(arrivee);
		    trajet.setArret(dto.getArret());
		    trajet.setDuree(dto.getDuree());
		    trajet.setPrix(dto.getPrix());
		    
		return trajetRepository.save(trajet);
	}
	
	public List<Trajet> getAllTrajets() {
		return trajetRepository.findAll();
	}
	

    public Optional<Trajet> getTrajetById(Long id) {
        return trajetRepository.findById(id);
    }

    public void supprimerTrajet(Long id) {
    	trajetRepository.deleteById(id);
    }

}
