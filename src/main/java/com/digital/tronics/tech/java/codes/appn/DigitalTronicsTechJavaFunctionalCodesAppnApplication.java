package com.digital.tronics.tech.java.codes.appn;

import com.digital.tronics.tech.java.codes.appn.services.DigitalTronicsBusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DigitalTronicsTechJavaFunctionalCodesAppnApplication {

	@Autowired
	private DigitalTronicsBusinessService digitalTronicsBusinessService;

	public static void main(String[] args) {





		SpringApplication.run(DigitalTronicsTechJavaFunctionalCodesAppnApplication.class, args);
	}

}
