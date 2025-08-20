package com.worldappli.reservation_billet.mapper;

import com.worldappli.reservation_billet.model.Paiement;
import com.worldappli.reservation_billet.model.Reservation;
import com.worldappli.reservation_billet.tdo.PaiementDTO;

public class PaiementMapper {

	public static PaiementDTO toDTO(Paiement paiement) {

		PaiementDTO dto = new PaiementDTO();
		dto.setId(paiement.getId());
		dto.setReservationId(paiement.getReservation().getId());
		dto.setMontant(paiement.getMontant());
		dto.setDatePaiement(paiement.getDatePaiement());
		dto.setModePaiement(paiement.getModePaiement());
		dto.setStatut(paiement.getStatut());
		return dto;
	}

	public static Paiement toEntity(PaiementDTO dto, Reservation reservation) {
		Paiement paiement = new Paiement();
		paiement.setId(dto.getId());
		paiement.setReservation(reservation);
		paiement.setMontant(dto.getMontant());
		paiement.setDatePaiement(dto.getDatePaiement());
		paiement.setModePaiement(dto.getModePaiement());
		paiement.setStatut(dto.getStatut());
		return paiement; 

	}
}
