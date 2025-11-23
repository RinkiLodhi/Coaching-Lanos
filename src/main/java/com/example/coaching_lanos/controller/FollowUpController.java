package com.example.coaching_lanos.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.coaching_lanos.model.FollowUp;
import com.example.coaching_lanos.service.FollowUpService;

@RestController
@RequestMapping("/api/v1")
public class FollowUpController {
	  private final FollowUpService followUpService;

	    public FollowUpController(FollowUpService followUpService) {
	        this.followUpService = followUpService;
	    }

	    @PostMapping("/follows")
	    public ResponseEntity<FollowUp> createFollowUp(@RequestBody FollowUp followUp) {
	        return ResponseEntity.ok(followUpService.createFollowUp(followUp));
	    }

	    @GetMapping("/follows/{id}")
	    public ResponseEntity<FollowUp> getFollowUpById(@PathVariable Long id) {
	        return ResponseEntity.ok(followUpService.getFollowUpById(id));
	    }

	    @GetMapping("/follows")
	    public ResponseEntity<List<FollowUp>> getAllFollowUps() {
	        return ResponseEntity.ok(followUpService.getAllFollowUps());
	    }

	    @PutMapping("/follows/{id}")
	    public ResponseEntity<FollowUp> updateFollowUp(@PathVariable Long id, @RequestBody FollowUp followUp) {
	        return ResponseEntity.ok(followUpService.updateFollowUp(id, followUp));
	    }

	    @DeleteMapping("/follows/{id}")
	    public ResponseEntity<String> deleteFollowUp(@PathVariable Long id) {
	        followUpService.deleteFollowUp(id);
	        return ResponseEntity.ok("FollowUp deleted successfully");
	    }
}
