package com.example.coaching_lanos.service;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.coaching_lanos.model.Demo;
import com.example.coaching_lanos.repository.DemoRepository;
@Service
public class DemoServiceImpl implements DemoService{
	 @Autowired
	    private DemoRepository demoRepository;

	@Override
	public Demo createDemo(Demo demo) {
		 return demoRepository.save(demo);
	}

	@Override
	 public List<Demo> getAllDemos() {
        return demoRepository.findAll();
		
	}

	@Override
	public Demo getDemoById(Long id) {
		 return demoRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Demo not found with ID: " + id));
	    }

	@Override
	public Demo updateDemo(Long id, Demo demo) {
		  Optional<Demo> existing = demoRepository.findById(id);
	        if (existing.isPresent()) {
	            Demo updated = existing.get();
	            updated.setStudentName(demo.getStudentName());
	            updated.setCourseName(demo.getCourseName());
	            updated.setDemoDate(demo.getDemoDate());
	            updated.setFeedback(demo.getFeedback());
	            updated.setStatus(demo.getStatus());
	            return demoRepository.save(updated);
	        } else {
	            throw new RuntimeException("Demo not found with ID: " + id);
	        }
		
	}

	@Override
	public String deleteDemo(Long id) {
		demoRepository.deleteById(id);
        return "Demo deleted successfully!";
	 }
	}

	
	

