package com.worldappli.reservation_billet.service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.worldappli.reservation_billet.mapper.PaiementMapper;
import com.worldappli.reservation_billet.model.Paiement;
import com.worldappli.reservation_billet.model.Reservation;
import com.worldappli.reservation_billet.repository.PaiementRepository;
import com.worldappli.reservation_billet.repository.ReservationRepository;
import com.worldappli.reservation_billet.tdo.PaiementDTO;

@Service
public class PaiementService {

	@Autowired
	private final PaiementRepository paiementRepository;
	
	@Autowired
	private final ReservationRepository reservationRepository;

	public PaiementService(PaiementRepository paiementRepository, ReservationRepository reservationRepository) {
		super();
		this.paiementRepository = paiementRepository;
		this.reservationRepository = reservationRepository;
	}
	
	public List<PaiementDTO> getAll() {
        return paiementRepository.findAll()
                .stream()
                .map(PaiementMapper::toDTO)
                .collect(Collectors.toList());
    }

    public PaiementDTO getById(Long id) {
        return paiementRepository.findById(id)
                .map(PaiementMapper::toDTO)
                .orElse(null);
    }

    public PaiementDTO save(PaiementDTO dto) {
        Reservation reservation = reservationRepository.findById(dto.getReservationId())
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée"));
        dto.setDatePaiement(Timestamp.from(Instant.now()));
        Paiement paiement = PaiementMapper.toEntity(dto, reservation);
        return PaiementMapper.toDTO(paiementRepository.save(paiement));
    }

    public void delete(Long id) {
        paiementRepository.deleteById(id);
    }
}
