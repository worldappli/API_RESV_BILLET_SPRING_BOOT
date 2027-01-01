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
@Table(name="transport")

public class Transport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "compagnie_id")
    @JsonIncludeProperties({"id", "nom"})
    private Compagnie compagnie;
    
//  @OneToMany(mappedBy = "transport", cascade = CascadeType.ALL)
//  @JsonManagedReference
//  private List<Trajet> trajets;

    private String type;
    private String numero;
    private int capacite;

    // Getters et Setters
    
    public Long getId() {
        return id;
    }

//    public List<Trajet> getTrajet() {
//		return trajets;
//	}
//
//	public void setTrajet(List<Trajet> trajet) {
//		this.trajets = trajet;
//	}

	public void setId(Long id) {
        this.id = id;
    }

    public Compagnie getCompagnie() {
        return compagnie;
    }

    public void setCompagnie(Compagnie compagnie) {
        this.compagnie = compagnie;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }
}