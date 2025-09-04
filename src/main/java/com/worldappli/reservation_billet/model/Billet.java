package com.worldappli.reservation_billet.model;

import java.sql.Timestamp;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="billet")
public class Billet {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    @Column(name = "code_billet", nullable = false, unique = true)
    private String codeBillet;

    @Column(name = "date_emission", nullable = false)
    private Timestamp dateEmission;

    @Column(name = "format", nullable = false)
    private String format;
    
    //setters & getters

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Reservation getReservation() {
		return reservation;
	}

	public void setReservation(Reservation reservation) {
		this.reservation = reservation;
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
