package com.worldappli.reservation_billet.tdo;


import java.sql.Timestamp;
import java.time.LocalDateTime;

public class BilletDTO {

	private Long id;
	private Long reservationId;
	private String codeBillet;
	private Timestamp dateEmission;
	private String format;

	// setters & getters

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getReservationId() {
		return reservationId;
	}
	public void setReservationId(Long reservationId) {
		this.reservationId = reservationId;
	}
	public String getCodeBillet() {
		return codeBillet;
	}
	public void setCodeBillet(String codeBillet) {
		this.codeBillet = codeBillet;
	}
	public Timestamp getDateEmission() {
		return dateEmission;
	}
	public void setDateEmission(Timestamp dateEmission) {
		this.dateEmission = dateEmission;
	}
	public String getFormat() {
		return format;
	}
	public void setFormat(String format) {
		this.format = format;
	}



}
