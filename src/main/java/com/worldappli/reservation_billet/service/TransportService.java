package com.worldappli.reservation_billet.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.worldappli.reservation_billet.model.Compagnie;
import com.worldappli.reservation_billet.model.Transport;
import com.worldappli.reservation_billet.repository.CompagnieRepository;
import com.worldappli.reservation_billet.repository.TransportRepository;
import com.worldappli.reservation_billet.security.CompteConnecte;
import com.worldappli.reservation_billet.security.ControleAcces;

@Service
public class TransportService {

    private final TransportRepository transportRepository;
    private final CompagnieRepository compagnieRepository;
    private final ControleAcces acces;

    public TransportService(TransportRepository transportRepository, CompagnieRepository compagnieRepository, ControleAcces acces) {
        this.transportRepository = transportRepository;
        this.compagnieRepository = compagnieRepository;
        this.acces = acces;
    }

    /** Toujours une création, rattachée à la compagnie connectée (l'admin choisit la compagnie). */
    public Transport save(Transport transport) {
        CompteConnecte compte = acces.compte();
        Long compagnieId = compte.id();
        if (compte.admin()) {
            Compagnie choisie = transport.getCompagnie();
            if (choisie == null || choisie.getId() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Compagnie obligatoire");
            }
            compagnieId = choisie.getId();
        }
        transport.setId(null);
        transport.setCompagnie(compagnieRepository.findById(compagnieId)
                .orElseThrow(() -> ControleAcces.introuvable("Compagnie non trouvée")));
        return transportRepository.save(transport);
    }

    public List<Transport> getAllTransports() {
        return transportRepository.findAll();
    }

    public Optional<Transport> getTransportById(Long id) {
        return transportRepository.findById(id);
    }

    public void supprimerTransport(Long id) {
        Transport transport = transportRepository.findById(id)
                .orElseThrow(() -> ControleAcces.introuvable("Transport non trouvé"));
        acces.exigerGestion(transport.getCompagnie());
        transportRepository.delete(transport);
    }
}
