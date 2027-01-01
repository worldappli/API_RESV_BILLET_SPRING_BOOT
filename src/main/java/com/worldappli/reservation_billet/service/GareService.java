package com.worldappli.reservation_billet.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.worldappli.reservation_billet.model.Compagnie;
import com.worldappli.reservation_billet.model.Gare;
import com.worldappli.reservation_billet.repository.CompagnieRepository;
import com.worldappli.reservation_billet.repository.GareRepository;
import com.worldappli.reservation_billet.security.CompteConnecte;
import com.worldappli.reservation_billet.security.ControleAcces;

@Service
public class GareService {

    private final GareRepository gareRepository;
    private final CompagnieRepository compagnieRepository;
    private final ControleAcces acces;

    public GareService(GareRepository gareRepository, CompagnieRepository compagnieRepository, ControleAcces acces) {
        this.gareRepository = gareRepository;
        this.compagnieRepository = compagnieRepository;
        this.acces = acces;
    }

    /** Toujours une création, rattachée à la compagnie connectée (l'admin choisit la compagnie). */
    public Gare creerGare(Gare gare) {
        CompteConnecte compte = acces.compte();
        Long compagnieId = compte.id();
        if (compte.admin()) {
            Compagnie choisie = gare.getCompagnie();
            if (choisie == null || choisie.getId() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Compagnie obligatoire");
            }
            compagnieId = choisie.getId();
        }
        gare.setId(null);
        gare.setCompagnie(compagnieRepository.findById(compagnieId)
                .orElseThrow(() -> ControleAcces.introuvable("Compagnie non trouvée")));
        return gareRepository.save(gare);
    }

    public List<Gare> getAllGares() {
        return gareRepository.findAll();
    }

    public Optional<Gare> getGareById(Long id) {
        return gareRepository.findById(id);
    }

    public void supprimerGare(Long id) {
        Gare gare = gareRepository.findById(id)
                .orElseThrow(() -> ControleAcces.introuvable("Gare non trouvée"));
        acces.exigerGestion(gare.getCompagnie());
        gareRepository.delete(gare);
    }
}
