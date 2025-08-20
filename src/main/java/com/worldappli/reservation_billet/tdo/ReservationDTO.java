package com.worldappli.reservation_billet.tdo;

import java.time.LocalDateTime;

public class ReservationDTO {
    private Long id;
    private Long utilisateurId;
    private Long horaireId;
    private LocalDateTime dateReservation;
    private String statut;
    
    // getters & setters
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getUtilisateurId() {
		return utilisateurId;
	}
	public void setUtilisateurId(Long utilisateurId) {
		this.utilisateurId = utilisateurId;
	}
	public Long getHoraireId() {
		return horaireId;
	}
	public void setHoraireId(Long horaireId) {
		this.horaireId = horaireId;
	}
	public LocalDateTime getDateReservation() {
		return dateReservation;
	}
	public void setDateReservation(LocalDateTime dateReservation) {
		this.dateReservation = dateReservation;
	}
	public String getStatut() {
		return statut;
	}
	public void setStatut(String statut) {
		this.statut = statut;
	}

}
