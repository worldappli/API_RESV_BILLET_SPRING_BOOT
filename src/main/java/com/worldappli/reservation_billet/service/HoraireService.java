package com.worldappli.reservation_billet.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.worldappli.reservation_billet.mapper.HoraireMapper;
import com.worldappli.reservation_billet.model.Horaire;
import com.worldappli.reservation_billet.model.Trajet;
import com.worldappli.reservation_billet.repository.HoraireRepository;
import com.worldappli.reservation_billet.repository.TrajetRepository;
import com.worldappli.reservation_billet.tdo.HoraireDTO;

@Service
public class HoraireService {
	
	@Autowired
	private final HoraireRepository horaireRepository;
	@Autowired
	private final TrajetRepository trajetRepository;

	public HoraireService(HoraireRepository horaireRepository, TrajetRepository trajetRepository) {
		this.horaireRepository = null;
		// TODO Auto-generated constructor stub
		this.trajetRepository = trajetRepository;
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

    public HoraireDTO save(HoraireDTO dto) {
        Trajet trajet = trajetRepository.findById(dto.getTrajetId())
                .orElseThrow(() -> new RuntimeException("Trajet non trouvé"));
        Horaire horaire = HoraireMapper.toEntity(dto, trajet);
        return HoraireMapper.toDTO(horaireRepository.save(horaire));
    }

    public void delete(Long id) {
        horaireRepository.deleteById(id);
    }
}
