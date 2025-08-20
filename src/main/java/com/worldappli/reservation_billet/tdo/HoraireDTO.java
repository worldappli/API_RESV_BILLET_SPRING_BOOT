package com.worldappli.reservation_billet.tdo;

import java.time.LocalDateTime;

public class HoraireDTO {

	private Long id;
	private Long trajetId;
	private LocalDateTime dateDepart;
	private LocalDateTime dateArrivee;
	
	// setters & getters
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getTrajetId() {
		return trajetId;
	}
	public void setTrajetId(Long trajetId) {
		this.trajetId = trajetId;
	}
	public LocalDateTime getDateDepart() {
		return dateDepart;
	}
	public void setDateDepart(LocalDateTime dateDepart) {
		this.dateDepart = dateDepart;
	}
	public LocalDateTime getDateArrivee() {
		return dateArrivee;
	}
	public void setDateArrivee(LocalDateTime dateArrivee) {
		this.dateArrivee = dateArrivee;
	}

	
}
