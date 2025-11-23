package com.example.coaching_lanos.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.coaching_lanos.model.Registration;
import com.example.coaching_lanos.repository.RegistrationRepository;
@Service
public class RegistrationServiceImpl implements RegistrationService {
	
	 @Autowired
	    private RegistrationRepository registrationRepository;


	@Override
	public Registration saveRegistration(Registration registration) {
		 return registrationRepository.save(registration);
	}

	@Override
	public Registration updateRegistration(Long id, Registration registration) {
		Registration existing = registrationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registration not found"));
        existing.setName(registration.getName());
        existing.setMobileNumber(registration.getMobileNumber());
        existing.setCollageName(registration.getCollageName());
        existing.setCourseName(registration.getCourseName());
        existing.setFees(registration.getFees());
        existing.setBranch(registration.getBranch());
        existing.setSemester(registration.getSemester());
        existing.setYearOfStudy(registration.getYearOfStudy());
        existing.setEmail(registration.getEmail());
        existing.setTotalScholarship(registration.getTotalScholarship());
        existing.setPinId(registration.getPinId());
        existing.setSmaagrId(registration.getSmaagrId());
        existing.setAadharNumber(registration.getAadharNumber());
        return registrationRepository.save(existing);
		
	}

	@Override
	public List<Registration> getAllRegistrations() {
		return registrationRepository.findAll();
		
	}

	@Override
	public Registration getRegistrationById(Long id) {
		return registrationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registration not found"));
		
	}

	@Override
	public void deleteRegistration(Long id) {
		 registrationRepository.deleteById(id);	
		
	}

}
