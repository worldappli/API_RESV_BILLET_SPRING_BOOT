package com.worldappli.reservation_billet.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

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

    public HoraireService(HoraireRepository horaireRepository, TrajetRepository trajetRepository, ControleAcces acces) {
        this.horaireRepository = horaireRepository;
        this.trajetRepository = trajetRepository;
        this.acces = acces;
    }

    public List<HoraireDTO> getAll() {
        return horaireRepository.findAll()
                .stream()
                .map(HoraireMapper::toDTO)
                .collect(Collectors.toList());
    }

    public HoraireDTO getById(Long id) {
        return horaireRepository.findById(id)
                .map(HoraireMapper::toDTO)
                .orElse(null);
    }

    public HoraireDTO create(HoraireDTO dto) {
        dto.setId(null);
        return enregistrer(dto);
    }

    public HoraireDTO update(Long id, HoraireDTO dto) {
        acces.exigerGestion(charger(id).getTrajet());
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
        return HoraireMapper.toDTO(horaireRepository.save(HoraireMapper.toEntity(dto, trajet)));
    }

    private Horaire charger(Long id) {
        return horaireRepository.findById(id)
                .orElseThrow(() -> ControleAcces.introuvable("Horaire non trouvé"));
    }
}
