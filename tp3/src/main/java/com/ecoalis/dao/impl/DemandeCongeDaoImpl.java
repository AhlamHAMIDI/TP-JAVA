package com.ecoalis.dao.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ecoalis.dao.DemandeCongeDao;
import com.ecoalis.model.DemandeConge;

@Repository
public class DemandeCongeDaoImpl implements DemandeCongeDao {

   @Autowired
   private DemandeConge demandeConge;

   @Override
   public DemandeConge getDemandeEnCours() {
      return demandeConge;
   }
}
