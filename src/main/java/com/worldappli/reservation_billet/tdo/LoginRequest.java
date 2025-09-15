package com.worldappli.reservation_billet.tdo;

public class LoginRequest {
	private String email;
	private String password;
	private String statut;
	
	// setters & getters
	
	public String getPassword() {
		return password;
	}
	public String getStatut() {
		return statut;
	}
	public void setStatut(String statut) {
		this.statut = statut;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

	
}
