package com.worldappli.reservation_billet.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.sql.Timestamp;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="compagnie")

public class Compagnie {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
	
//	@OneToMany(mappedBy = "compagnie",  cascade = CascadeType.ALL)
//	@JsonManagedReference
//	private List<Transport> transports;


    private String nom;
    private String adresse;

//    public List<Transport> getTransports() {
//		return transports;
//	}
//
//	public void setTransports(List<Transport> transports) {
//		this.transports = transports;
//	}

	@Column(unique = true)
    private String email;

    @JsonIgnore
    private String motDePasse;
    private String telephone;
    @JsonIgnore
    private String verificationToken;
    
    @Column(name="date_creation")
    private Timestamp dateCreation;
    
    private String statut;

    // getters & setters
    
    
    
	public Long getId() {
		return id;
	}

	public String getVerificationToken() {
		return verificationToken;
	}

	public void setVerificationToken(String verificationToken) {
		this.verificationToken = verificationToken;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getAdresse() {
		return adresse;
	}

	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMotDePasse() {
		return motDePasse;
	}

	public void setMotDePasse(String motDePasse) {
		this.motDePasse = motDePasse;
	}

	public String getTelephone() {
		return telephone;
	}

	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}

	public Timestamp getDateCreation() {
		return dateCreation;
	}

	public void setDateCreation(Timestamp dateCreation) {
		this.dateCreation = dateCreation;
	}

	public String getStatut() {
		return statut;
	}

	public void setStatut(String statut) {
		this.statut = statut;
	}
	
	// Getters and setters
    
    

}
