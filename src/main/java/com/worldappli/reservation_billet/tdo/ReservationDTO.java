package com.worldappli.reservation_billet.tdo;

import java.time.LocalDateTime;

public class ReservationDTO {
    private Long id;
    private Long utilisateurId;
    private Long horaireId;
    private LocalDateTime dateReservation;
    private String statut;
    private String nom_passager;
    private String prenom_passager;
    
    // getters & setters
    
    
	public Long getId() {
		return id;
	}
	public String getNom_passager() {
		return nom_passager;
	}
	public void setNom_passager(String nom_passager) {
		this.nom_passager = nom_passager;
	}
	public String getPrenom_passager() {
		return prenom_passager;
	}
	public void setPrenom_passager(String prenom_passager) {
		this.prenom_passager = prenom_passager;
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
