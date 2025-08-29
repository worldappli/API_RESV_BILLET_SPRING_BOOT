package com.worldappli.reservation_billet.mapper;

import com.worldappli.reservation_billet.model.Horaire;
import com.worldappli.reservation_billet.model.Reservation;
import com.worldappli.reservation_billet.model.Utilisateur;
import com.worldappli.reservation_billet.tdo.ReservationDTO;

public class ReservationMapper {

	public static ReservationDTO toDTO(Reservation reservation) {
		ReservationDTO dto = new ReservationDTO();
		dto.setId(reservation.getId());
		dto.setUtilisateurId(reservation.getUtilisateur().getId());
		dto.setHoraireId(reservation.getHoraire().getId());
		dto.setDateReservation(reservation.getDateReservation());
		dto.setNom_passager(reservation.getNom_passager());
		dto.setPrenom_passager(reservation.getPrenom_passager());
		dto.setStatut(reservation.getStatut());
		return dto;
	}
	
	public static Reservation toEntity(ReservationDTO dto, Utilisateur utilisateur, Horaire horaire) {
		Reservation reservation = new Reservation();
        reservation.setId(dto.getId());
        reservation.setUtilisateur(utilisateur);
        reservation.setHoraire(horaire);
        reservation.setDateReservation(dto.getDateReservation());
        reservation.setNom_passager(dto.getNom_passager());
        reservation.setPrenom_passager(dto.getPrenom_passager());
        reservation.setStatut(dto.getStatut());
        return reservation;
		
	}

}
