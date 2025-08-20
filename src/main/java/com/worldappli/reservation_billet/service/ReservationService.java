package com.worldappli.reservation_billet.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.worldappli.reservation_billet.mapper.ReservationMapper;
import com.worldappli.reservation_billet.model.Horaire;
import com.worldappli.reservation_billet.model.Reservation;
import com.worldappli.reservation_billet.model.Utilisateur;
import com.worldappli.reservation_billet.repository.HoraireRepository;
import com.worldappli.reservation_billet.repository.ReservationRepository;
import com.worldappli.reservation_billet.repository.UtilisateurRepository;
import com.worldappli.reservation_billet.tdo.ReservationDTO;

@Service
public class ReservationService {
	
	@Autowired
	ReservationRepository reservationRepository;
	@Autowired
	UtilisateurRepository utilisateurRepository;
	@Autowired
	HoraireRepository horaireRepository;

	public ReservationService(ReservationRepository reservationRepository, UtilisateurRepository utilisateurRepository,
			HoraireRepository horaireRepository) {
		super();
		this.reservationRepository = reservationRepository;
		this.utilisateurRepository = utilisateurRepository;
		this.horaireRepository = horaireRepository;
	}
	

    public List<ReservationDTO> getAll() {
        return reservationRepository.findAll()
                .stream()
                .map(ReservationMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ReservationDTO getById(Long id) {
        return reservationRepository.findById(id)
                .map(ReservationMapper::toDTO)
                .orElse(null);
    }

    public ReservationDTO save(ReservationDTO dto) {
        Utilisateur utilisateur = utilisateurRepository.findById(dto.getUtilisateurId())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        Horaire horaire = horaireRepository.findById(dto.getHoraireId())
                .orElseThrow(() -> new RuntimeException("Horaire non trouvé"));

        Reservation reservation = ReservationMapper.toEntity(dto, utilisateur, horaire);
        return ReservationMapper.toDTO(reservationRepository.save(reservation));
    }

    public void delete(Long id) {
        reservationRepository.deleteById(id);
    }

}
