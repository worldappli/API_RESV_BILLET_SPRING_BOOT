package com.worldappli.reservation_billet.tdo;


import java.sql.Timestamp;
import java.util.List;

public class CompagnieDTO {
    private Long id;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;
    private Timestamp dateCreation;
    private String statut;
    private String motDePasse;

    // Liste d'identifiants ou d'objets transport selon besoin
   // private List<TransportDTO> transports;

    // Getters & Setters

    public String getMotDePasse() {
		return motDePasse;
	}

	public void setMotDePasse(String motDePasse) {
		this.motDePasse = motDePasse;
	}

	public Long getId() {
        return id;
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

//    public List<TransportDTO> getTransports() {
//        return transports;
//    }
//
//    public void setTransports(List<TransportDTO> transports) {
//        this.transports = transports;
//    }
}
