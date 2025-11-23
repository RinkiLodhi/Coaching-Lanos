package com.example.coaching_lanos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.coaching_lanos.model.FollowUp;
import com.example.coaching_lanos.repository.FollowUpRepository;

@Service
public class FollowUpServiceImpl implements FollowUpService {
	 private final FollowUpRepository followUpRepository;

	    public FollowUpServiceImpl(FollowUpRepository followUpRepository) {
	        this.followUpRepository = followUpRepository;
	    }

		@Override
		public FollowUp createFollowUp(FollowUp followUp) {
			return followUpRepository.save(followUp);
		}

		@Override
		public FollowUp getFollowUpById(Long id) {
			return followUpRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("FollowUp not found with id: " + id));
	    }

		@Override
		public List<FollowUp> getAllFollowUps() {
			 return followUpRepository.findAll();
		}

		@Override
		public FollowUp updateFollowUp(Long id, FollowUp followUp) {
			 FollowUp existing = getFollowUpById(id);
		        existing.setFollowUpDate(followUp.getFollowUpDate());
		        existing.setRemarks(followUp.getRemarks());
		        existing.setStatus(followUp.getStatus());
		        return followUpRepository.save(existing);
		}

		@Override
		public void deleteFollowUp(Long id) {
			 followUpRepository.deleteById(id);
			
		}
		}


