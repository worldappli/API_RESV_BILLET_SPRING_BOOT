package com.worldappli.reservation_billet.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="trajet")
public class Trajet {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private int duree;

    private BigDecimal prix;
    private String arret;

    @ManyToOne
    @JoinColumn(name = "transport_id")
    @JsonIgnoreProperties("trajet")
    private Transport transport;

    @ManyToOne
    @JoinColumn(name = "depart_id")
    @JsonIgnoreProperties("trajet")
    private Gare gare_depart;

    @ManyToOne
    @JoinColumn(name = "arrivee_id")
    @JsonIgnoreProperties("trajet")
    private Gare gare_arrivee;

    
    // Getters et Setters
   

	public Long getId() {
		return id;
	}

	public String getArret() {
		return arret;
	}

	public void setArret(String arret) {
		this.arret = arret;
	}

	public Gare getGare_arrivee() {
		return gare_arrivee;
	}

	public void setGare_arrivee(Gare gare_arrivee) {
		this.gare_arrivee = gare_arrivee;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public int getDuree() {
		return duree;
	}

	public void setDuree(int duree) {
		this.duree = duree;
	}

	public BigDecimal getPrix() {
		return prix;
	}

	public void setPrix(BigDecimal prix) {
		this.prix = prix;
	}

	public Transport getTransport() {
		return transport;
	}

	public void setTransport(Transport transport) {
		this.transport = transport;
	}

	public Gare getGare_depart() {
		return gare_depart;
	}

	public void setGare_depart(Gare gare_depart) {
		this.gare_depart = gare_depart;
	}


}
