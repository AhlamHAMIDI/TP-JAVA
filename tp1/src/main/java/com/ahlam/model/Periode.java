package com.ahlam.model;

import org.apache.commons.lang.builder.ToStringBuilder;

public class Periode {

	private String dateDebut;
	private int nbJours;

	public String getDateDebut() {
		return dateDebut;
	}
	public void setDateDebut(String dateDebut) {
		this.dateDebut = dateDebut;
	}
	public int getNbJours() {
		return nbJours;
	}
	public void setNbJours(int nbJours) {
		this.nbJours = nbJours;
	}

	public String toString() {
		return new ToStringBuilder(this).
				append("dateDebut",dateDebut).
				append("nbJours",nbJours).toString();
	}
}
