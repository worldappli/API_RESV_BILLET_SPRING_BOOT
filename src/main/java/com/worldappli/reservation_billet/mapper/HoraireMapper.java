package com.worldappli.reservation_billet.mapper;

import com.worldappli.reservation_billet.model.Horaire;
import com.worldappli.reservation_billet.model.Trajet;
import com.worldappli.reservation_billet.tdo.HoraireDTO;

public class HoraireMapper {

	public static HoraireDTO toDTO(Horaire horaire) {
		HoraireDTO dto = new HoraireDTO();
		
		dto.setId(horaire.getId());
		dto.setTrajetId(horaire.getTrajet().getId());
		dto.setDateDepart(horaire.getDateDepart());
		dto.setDateArrivee(horaire.getDateArrivee());
		dto.setNombre_place(horaire.getNombre_place());

		return dto;

	}

	public static Horaire toEntity(HoraireDTO dto, Trajet trajet) {
        Horaire horaire = new Horaire();
        horaire.setId(dto.getId());
        horaire.setTrajet(trajet);
        horaire.setDateDepart(dto.getDateDepart());
        horaire.setDateArrivee(dto.getDateArrivee());
        horaire.setNombre_place(dto.getNombre_place());
        return horaire;
    }
}
