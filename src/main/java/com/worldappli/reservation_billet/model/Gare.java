package com.worldappli.reservation_billet.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="gare")
public class Gare {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
//	@OneToMany(mappedBy = "gare_depart", cascade = CascadeType.ALL)
//	//@JsonManagedReference
//	private List<Trajet> trajets_depart;
//	
//	@OneToMany(mappedBy = "gare_arrivee", cascade = CascadeType.ALL)
//	//@JsonManagedReference
//	private List<Trajet> trajets_arrivee;

	private String nom ;
	private String ville;
	private String pays;
	private String localisation;

	@ManyToOne
    @JoinColumn(name = "compagnie_id")
    @JsonIncludeProperties({"id", "nom"})
    private Compagnie compagnie;
	
	  // Getters et Setters
	
	
	
	public Long getId() {
		return id;
	}

	public Compagnie getCompagnie() {
		return compagnie;
	}

	public void setCompagnie(Compagnie compagnie) {
		this.compagnie = compagnie;
	}

	public void setId(Long id) {
		this.id = id;
	}
	public String getLocalisation() {
		return localisation;
	}

	public void setLocalisation(String localisation) {
		this.localisation = localisation;
	}

	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getVille() {
		return ville;
	}
	public void setVille(String ville) {
		this.ville = ville;
	}
	public String getPays() {
		return pays;
	}
	public void setPays(String pays) {
		this.pays = pays;
	}

//	public List<Trajet> getTrajets_depart() {
//		return trajets_depart;
//	}
//
//	public void setTrajets_depart(List<Trajet> trajets_depart) {
//		this.trajets_depart = trajets_depart;
//	}
	
	

}
