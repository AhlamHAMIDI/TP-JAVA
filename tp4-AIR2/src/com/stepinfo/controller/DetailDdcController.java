package com.stepinfo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.stepinfo.model.DemandeConge;
import com.stepinfo.service.DemandeCongeServiceMock;
import com.stepinfo.service.DemandeCongeServiceMock2;

@Controller
public class DetailDdcController {

   private DemandeCongeServiceMock demandeCongeService = new DemandeCongeServiceMock();

   @Autowired
   private DemandeCongeServiceMock2 demandeCongeService2;
   
   @RequestMapping(value = "/detailDdc")
   public ModelAndView detail(@RequestParam int ddcId) {

      // DemandeConge demandeConge = demandeCongeService.getDemandeConge(ddcId);
      // puis :
      DemandeConge demandeConge = demandeCongeService2.getDemandeCongeFromContext(ddcId);

      Map<String, Object> model = new HashMap<String, Object>();

      model.put("demandeConge", demandeConge);

      return new ModelAndView("detailDdc", model);
   }
}
