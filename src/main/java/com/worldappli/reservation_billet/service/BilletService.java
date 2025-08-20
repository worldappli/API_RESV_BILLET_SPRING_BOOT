package com.worldappli.reservation_billet.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.worldappli.reservation_billet.mapper.BilletMapper;
import com.worldappli.reservation_billet.model.Billet;
import com.worldappli.reservation_billet.model.Reservation;
import com.worldappli.reservation_billet.repository.BilletRepository;
import com.worldappli.reservation_billet.repository.ReservationRepository;
import com.worldappli.reservation_billet.tdo.BilletDTO;

@Service
public class BilletService {
	
	@Autowired
	private final BilletRepository billetRepository;
	@Autowired
	private final ReservationRepository reservationRepository;
	

	
	public BilletService(BilletRepository billetRepository, ReservationRepository reservationRepository) {
		super();
		this.billetRepository = billetRepository;
		this.reservationRepository = reservationRepository;
	}

	public List<BilletDTO> getAll() {
        return billetRepository.findAll()
                .stream()
                .map(BilletMapper::toDTO)
                .collect(Collectors.toList());
    }

    public BilletDTO getById(Long id) {
        return billetRepository.findById(id)
                .map(BilletMapper::toDTO)
                .orElse(null);
    }

    public BilletDTO save(BilletDTO dto) {
        Reservation reservation = reservationRepository.findById(dto.getReservationId())
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée"));

        Billet billet = BilletMapper.toEntity(dto, reservation);
        return BilletMapper.toDTO(billetRepository.save(billet));
    }

    public void delete(Long id) {
        billetRepository.deleteById(id);
    }
	
	

}
