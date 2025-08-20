package com.worldappli.reservation_billet.mapper;

import com.worldappli.reservation_billet.model.Billet;
import com.worldappli.reservation_billet.model.Reservation;
import com.worldappli.reservation_billet.tdo.BilletDTO;

public class BilletMapper {

	public static BilletDTO toDTO(Billet billet) {

		BilletDTO dto = new BilletDTO();

		dto.setId(billet.getId());
		dto.setReservationId(billet.getReservation().getId());
		dto.setCodeBillet(billet.getCodeBillet());
		dto.setDateEmission(billet.getDateEmission());
		dto.setFormat(billet.getFormat());

		return dto;

	}

	public static Billet toEntity(BilletDTO dto, Reservation reservation) {
		
		Billet billet = new Billet();

		billet.setId(dto.getId());
		billet.setReservation(reservation);
		billet.setCodeBillet(dto.getCodeBillet());
		billet.setDateEmission(dto.getDateEmission());
		billet.setFormat(dto.getFormat());
		
		return billet;

	}

}
