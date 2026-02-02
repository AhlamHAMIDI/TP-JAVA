package com.ahlam.model;

import org.apache.commons.lang.builder.ToStringBuilder;

public class DemandeCongeSansModificateurs {
	private Collaborateur collaborateur;
	private Periode periode;
	
	
	public DemandeCongeSansModificateurs(Collaborateur collaborateur, Periode periode) {
		super();
		this.collaborateur = collaborateur;
		this.periode = periode;
	}


	public String toString() {
		return new ToStringBuilder(this).append("\n").
				append("collaborateur",collaborateur).append("\n").
				append("periode",periode).toString();
	}
}
