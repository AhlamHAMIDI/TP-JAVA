package com.ahlam.model;

import org.apache.commons.lang.builder.ToStringBuilder;

public class Collaborateur {

	private String nom;
	private String prenom;
	
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	
	public String toString() {
		return new ToStringBuilder(this).
				append("nom",nom).
				append("prenom",prenom).toString();
	}
	
}
