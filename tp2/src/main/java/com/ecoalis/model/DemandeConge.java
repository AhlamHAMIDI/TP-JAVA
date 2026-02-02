package com.ecoalis.model;

import org.apache.commons.lang.builder.ToStringBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;


public class DemandeConge {
	@Autowired 
	@Qualifier("collaborateur")
	private Collaborateur collaborateur;
	@Autowired
   private Periode periode;

	
   public DemandeConge() {
		super();
		// TODO Auto-generated constructor stub
	}

public Collaborateur getCollaborateur() {
      return collaborateur;
   }

   public void setCollaborateur(Collaborateur collaborateur) {
      this.collaborateur = collaborateur;
   }

   public Periode getPeriode() {
      return periode;
   }

   public void setPeriode(Periode periode) {
      this.periode = periode;
   }
   
   @Override
   public String toString() {
      return ToStringBuilder.reflectionToString(this);
   }

}
