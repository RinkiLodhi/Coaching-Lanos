package com.example.coaching_lanos.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.coaching_lanos.model.Enquiry;
import com.example.coaching_lanos.repository.EnquiryRepository;

@Service
public class EnquiryServiceImpl implements EnquiryService {
	
@Autowired	
private EnquiryRepository enquiryRepository;

	@Override
	public Enquiry createEnquiry(Enquiry enquiry) {
		enquiry.setEnquiryDte(LocalDate.now());
		return enquiryRepository.save(enquiry);
	}

	@Override
	public List<Enquiry> getAllEnquiries() {
		 return enquiryRepository.findAll();
		
	}

	@Override
	public Enquiry getEnquiryById(Long id) {
		  return enquiryRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Enquiry not found with id: " + id));
	    }
	

	@Override
	public Enquiry updateEnquiry(Long id, Enquiry enquiry) {
		Enquiry existing = getEnquiryById(id);
        existing.setStudentName(enquiry.getStudentName());
        existing.setCourseInterested(enquiry.getCourseInterested());
        existing.setStatus(enquiry.getStatus());
        return enquiryRepository.save(existing);
	}

	@Override
	public void deleteEnquiry(Long id) {
		  enquiryRepository.deleteById(id);
		
	}

	
	
	
	
}
