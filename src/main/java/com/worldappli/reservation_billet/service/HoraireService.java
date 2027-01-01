package com.worldappli.reservation_billet.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.worldappli.reservation_billet.mapper.HoraireMapper;
import com.worldappli.reservation_billet.model.Horaire;
import com.worldappli.reservation_billet.model.Trajet;
import com.worldappli.reservation_billet.repository.HoraireRepository;
import com.worldappli.reservation_billet.repository.TrajetRepository;
import com.worldappli.reservation_billet.security.ControleAcces;
import com.worldappli.reservation_billet.tdo.HoraireDTO;

@Service
public class HoraireService {

    private final HoraireRepository horaireRepository;
    private final TrajetRepository trajetRepository;
    private final ControleAcces acces;
    private final PlacesService places;

    public HoraireService(HoraireRepository horaireRepository, TrajetRepository trajetRepository, ControleAcces acces,
            PlacesService places) {
        this.horaireRepository = horaireRepository;
        this.trajetRepository = trajetRepository;
        this.acces = acces;
        this.places = places;
    }

    public List<HoraireDTO> getAll() {
        Map<Long, Long> occupees = places.occupeesParHoraire();
        return horaireRepository.findAll()
                .stream()
                .map(horaire -> vue(horaire, occupees.getOrDefault(horaire.getId(), 0L)))
                .collect(Collectors.toList());
    }

    public HoraireDTO getById(Long id) {
        return horaireRepository.findById(id)
                .map(horaire -> vue(horaire, places.occupees(id)))
                .orElse(null);
    }

    public HoraireDTO create(HoraireDTO dto) {
        dto.setId(null);
        return enregistrer(dto);
    }

    @Transactional
    public HoraireDTO update(Long id, HoraireDTO dto) {
        acces.exigerGestion(charger(id).getTrajet());
        places.exigerCapacite(id, dto.getNombre_place());
        dto.setId(id);
        return enregistrer(dto);
    }

    public void delete(Long id) {
        Horaire horaire = charger(id);
        acces.exigerGestion(horaire.getTrajet());
        horaireRepository.delete(horaire);
    }

    private HoraireDTO enregistrer(HoraireDTO dto) {
        Trajet trajet = trajetRepository.findById(dto.getTrajetId())
                .orElseThrow(() -> ControleAcces.introuvable("Trajet non trouvé"));
        acces.exigerGestion(trajet);
        Horaire horaire = horaireRepository.save(HoraireMapper.toEntity(dto, trajet));
        return vue(horaire, places.occupees(horaire.getId()));
    }

    private static HoraireDTO vue(Horaire horaire, long occupees) {
        HoraireDTO dto = HoraireMapper.toDTO(horaire);
        dto.setPlaces_restantes(Math.max(0, horaire.getNombre_place() - occupees));
        return dto;
    }

    private Horaire charger(Long id) {
        return horaireRepository.findById(id)
                .orElseThrow(() -> ControleAcces.introuvable("Horaire non trouvé"));
    }
}
