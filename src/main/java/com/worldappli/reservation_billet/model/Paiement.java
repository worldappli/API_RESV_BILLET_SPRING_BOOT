package com.worldappli.reservation_billet.model;

import java.math.BigDecimal;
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
@Table(name="paiement")
public class Paiement {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne
	    @JoinColumn(name = "reservation_id", nullable = false)
	    private Reservation reservation;

	    @Column(name = "montant", nullable = false)
	    private BigDecimal montant;

	    @Column(name = "date_paiement", nullable = false)
	    private LocalDateTime datePaiement;

	    @Column(name = "mode_paiement", nullable = false)
	    private String modePaiement;

	    @Column(name = "statut", nullable = false)
	    private String statut;

	    
	    // getters & setters
	    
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
