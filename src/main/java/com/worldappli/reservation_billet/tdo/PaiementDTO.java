package com.worldappli.reservation_billet.tdo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaiementDTO {
	
    private Long id;
    private Long reservationId;
    private BigDecimal montant;
    private LocalDateTime datePaiement;
    private String modePaiement;
    private String statut;
    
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
	public BigDecimal getMontant() {
		return montant;
	}
	public void setMontant(BigDecimal montant) {
		this.montant = montant;
	}
	public LocalDateTime getDatePaiement() {
		return datePaiement;
	}
	public void setDatePaiement(LocalDateTime datePaiement) {
		this.datePaiement = datePaiement;
	}
	public String getModePaiement() {
		return modePaiement;
	}
	public void setModePaiement(String modePaiement) {
		this.modePaiement = modePaiement;
	}
	public String getStatut() {
		return statut;
	}
	public void setStatut(String statut) {
		this.statut = statut;
	}

}
