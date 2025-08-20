package com.worldappli.reservation_billet.tdo;

import java.math.BigDecimal;

public class TrajetDTO {
	private Long transportId;
    private Long gareDepartId;
    private Long gareArriveeId;
    private Integer duree;
    private BigDecimal prix;
    
    // getter et setters
	public Long getTransportId() {
		return transportId;
	}
	public void setTransportId(Long transportId) {
		this.transportId = transportId;
	}
	public Long getGareDepartId() {
		return gareDepartId;
	}
	public void setGareDepartId(Long gareDepartId) {
		this.gareDepartId = gareDepartId;
	}
	public Long getGareArriveeId() {
		return gareArriveeId;
	}
	public void setGareArriveeId(Long gareArriveeId) {
		this.gareArriveeId = gareArriveeId;
	}
	public Integer getDuree() {
		return duree;
	}
	public void setDuree(Integer duree) {
		this.duree = duree;
	}
	public BigDecimal getPrix() {
		return prix;
	}
	public void setPrix(BigDecimal prix) {
		this.prix = prix;
	}

    
}
