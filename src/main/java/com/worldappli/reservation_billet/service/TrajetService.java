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
import com.worldappli.reservation_billet.security.ControleAcces;
import com.worldappli.reservation_billet.tdo.TrajetDTO;

@Service
public class TrajetService {
	
	@Autowired
	private TrajetRepository trajetRepository;
	@Autowired
	private TransportRepository transportRepository;
	@Autowired
	private GareRepository gareRepository;
	@Autowired
	private ControleAcces acces;
	
	public Trajet creerTrajet(TrajetDTO dto) {
		
		 Transport transport = transportRepository.findById(dto.getTransportId())
		    		.orElseThrow(() -> ControleAcces.introuvable("Transport non trouvé"));
		    acces.exigerGestion(transport);
		    Gare depart = gareRepository.findById(dto.getGareDepartId())
		    		.orElseThrow(() -> ControleAcces.introuvable("Gare non trouvée"));
		    Gare arrivee = gareRepository.findById(dto.getGareArriveeId())
		    		.orElseThrow(() -> ControleAcces.introuvable("Gare non trouvée"));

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
    	Trajet trajet = trajetRepository.findById(id)
    			.orElseThrow(() -> ControleAcces.introuvable("Trajet non trouvé"));
    	acces.exigerGestion(trajet);
    	trajetRepository.delete(trajet);
    }

}
