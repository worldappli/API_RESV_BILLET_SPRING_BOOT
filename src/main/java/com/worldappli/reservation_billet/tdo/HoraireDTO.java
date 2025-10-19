package com.worldappli.reservation_billet.tdo;

import java.time.LocalDateTime;

public class HoraireDTO {

	private Long id;
	private Long trajetId;
	private LocalDateTime dateDepart;
	private LocalDateTime dateArrivee;
	private Integer nombre_place;
	
	// setters & getters
	
	public Long getId() {
		return id;
	}
	public Integer getNombre_place() {
		return nombre_place;
	}
	public void setNombre_place(Integer nombre_place) {
		this.nombre_place = nombre_place;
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
