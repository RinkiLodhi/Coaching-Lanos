package com.example.coaching_lanos.service;

import java.util.List;

import com.example.coaching_lanos.model.Registration;

public interface RegistrationService {

	Registration saveRegistration(Registration registration);
	
	Registration updateRegistration(Long id, Registration registration);

	List<Registration> getAllRegistrations();

	Registration getRegistrationById(Long id);
	 
	void deleteRegistration(Long id);

	
	

}
