package com.example.coaching_lanos.service;

import java.util.List;
import com.example.coaching_lanos.model.Enquiry;

public interface EnquiryService {
	
	Enquiry createEnquiry(Enquiry enquiry);
	
	List<Enquiry> getAllEnquiries();
	
	Enquiry getEnquiryById(Long id);
	
	Enquiry updateEnquiry(Long id,Enquiry enquiry);
	
	void deleteEnquiry(Long id);

	

	
	
	
}
