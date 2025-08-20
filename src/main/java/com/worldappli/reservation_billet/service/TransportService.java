package com.worldappli.reservation_billet.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.worldappli.reservation_billet.model.Transport;
import com.worldappli.reservation_billet.repository.TransportRepository;

@Service
public class TransportService {

    @Autowired
    private TransportRepository transportRepository;

    public List<Transport> getAllTransports() {
        return transportRepository.findAll();
    }

    public Transport save(Transport transport) {
        return transportRepository.save(transport);
    }
    public Optional<Transport> getTransportById(Long id) {
    	return transportRepository.findById(id);
		
	}
    public void supprimerTransport(Long id) {
    	transportRepository.deleteById(id);
		
	}
}
