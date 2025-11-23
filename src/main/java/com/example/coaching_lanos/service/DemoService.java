package com.example.coaching_lanos.service;

import java.util.List;

import com.example.coaching_lanos.model.Demo;

public interface DemoService {

	Demo createDemo(Demo demo);

	List<Demo> getAllDemos();

	Demo getDemoById(Long id);

	Demo updateDemo(Long id, Demo demo);

	String deleteDemo(Long id);

	

    
}
