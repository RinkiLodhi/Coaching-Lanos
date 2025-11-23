package com.example.coaching_lanos.service;

import java.util.List;

import com.example.coaching_lanos.model.FollowUp;

public interface FollowUpService {

	FollowUp createFollowUp(FollowUp followUp);

	FollowUp getFollowUpById(Long id);

	List<FollowUp> getAllFollowUps();

	FollowUp updateFollowUp(Long id, FollowUp followUp);

	void deleteFollowUp(Long id);
	 
}
