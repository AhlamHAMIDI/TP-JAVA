package com.ahlam;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

import com.ahlam.model.DemandeConge;
import com.ahlam.model.DemandeCongeSansModificateurs;

public class TP1 {

	public TP1() {

	}

	private void go() {
		BeanFactory factory = new XmlBeanFactory(new ClassPathResource("applicationContext.xml"));
		DemandeConge demande =  (DemandeConge) factory.getBean("demandeConge");
		DemandeConge demande2 =  (DemandeConge) factory.getBean("demandeConge");
		System.out.println(demande);
		System.out.println("*********");
		System.out.println(demande2);
		
		DemandeCongeSansModificateurs dem = (DemandeCongeSansModificateurs) factory.getBean("demandeCongeSansModificateurs");
		System.out.println("_________");
		System.out.println(dem);

	}

	public static void main(String[] args) {
		new TP1().go();
	}
}
