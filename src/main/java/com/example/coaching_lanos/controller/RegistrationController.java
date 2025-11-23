package com.example.coaching_lanos.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.coaching_lanos.model.Registration;
import com.example.coaching_lanos.service.RegistrationService;

@RestController
@RequestMapping("/api/v1")
public class RegistrationController {
	
	  @Autowired
	    private RegistrationService registrationService;

	
	    @PostMapping("/regist")
	    public ResponseEntity<Registration> create(@RequestBody Registration registration) {
	        return ResponseEntity.ok(registrationService.saveRegistration(registration));
	    }

	  
	    @GetMapping("/regist")
	    public ResponseEntity<List<Registration>> getAll() {
	        return ResponseEntity.ok(registrationService.getAllRegistrations());
	    }

	   
	    @GetMapping("/regist/{id}")
	    public ResponseEntity<Registration> getOne(@PathVariable Long id) {
	        return ResponseEntity.ok(registrationService.getRegistrationById(id));
	    }

	    
	    @PutMapping("/regist/{id}")
	    public ResponseEntity<Registration> update(@PathVariable Long id, @RequestBody Registration registration) {
	        return ResponseEntity.ok(registrationService.updateRegistration(id, registration));
	    }
         
	    @PatchMapping("/regist/{id}/fees")
	    public ResponseEntity<Registration> updateFees( @PathVariable Long id, @RequestParam Double fees) {

	        Registration reg = registrationService.getRegistrationById(id); 
	        reg.setFees(fees);                                              
	        Registration updated = registrationService.saveRegistration(reg); 
	        return ResponseEntity.ok(updated);                              
	    }
	    
	    @DeleteMapping("/regist/{id}")
	    public ResponseEntity<String> delete(@PathVariable Long id) {
	        registrationService.deleteRegistration(id);
	        return ResponseEntity.ok("Registration deleted successfully");
	    }
}
