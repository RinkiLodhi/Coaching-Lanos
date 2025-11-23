package com.example.coaching_lanos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.coaching_lanos.model.Enquiry;
import com.example.coaching_lanos.service.EnquiryService;


@RestController
@RequestMapping("/api/v1")
public class EnquiryController {

	@Autowired
    private final EnquiryService enquiryService;

    public EnquiryController(EnquiryService enquiryService) {
        this.enquiryService = enquiryService;
    }

    @PostMapping("/enquiries")
    public ResponseEntity<Enquiry> create(@RequestBody Enquiry enquiry) {
        return ResponseEntity.ok(enquiryService.createEnquiry(enquiry));
    }

    @GetMapping("/enquiries")
    public ResponseEntity<List<Enquiry>> getAll() {
        return ResponseEntity.ok(enquiryService.getAllEnquiries());
    }

    @GetMapping("/enquiries/{id}")
    public ResponseEntity<Enquiry> getById(@PathVariable Long id) {
        return ResponseEntity.ok(enquiryService.getEnquiryById(id));
    }

    @PutMapping("/enquiries/{id}")
    public ResponseEntity<Enquiry> update(@PathVariable Long id, @RequestBody Enquiry enquiry) {
        return ResponseEntity.ok(enquiryService.updateEnquiry(id, enquiry));
    }

    @DeleteMapping("/enquiries/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        enquiryService.deleteEnquiry(id);
        return ResponseEntity.ok("Enquiry deleted successfully");
    }
	
	

}