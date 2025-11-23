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

import com.example.coaching_lanos.model.Demo;
import com.example.coaching_lanos.service.DemoService;

@RestController
@RequestMapping("api/v1")
public class DemoController {
	

    @Autowired
    private DemoService demoService;

    
    @PostMapping("/demos")
    public ResponseEntity<Demo> createDemo(@RequestBody Demo demo) {
        Demo savedDemo = demoService.createDemo(demo);
        return ResponseEntity.ok(savedDemo);
    }

    
    @GetMapping("/demos")
    public ResponseEntity<List<Demo>> getAllDemos() {
        return ResponseEntity.ok(demoService.getAllDemos());
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<Demo> getDemoById(@PathVariable Long id) {
        return ResponseEntity.ok(demoService.getDemoById(id));
    }

    
    @PutMapping("/demos/{id}")
    public ResponseEntity<Demo> updateDemo(@PathVariable Long id, @RequestBody Demo demo) {
        Demo updatedDemo = demoService.updateDemo(id, demo);
        return ResponseEntity.ok(updatedDemo);
    }

   
    @DeleteMapping("/demos/{id}")
    public ResponseEntity<String> deleteDemo(@PathVariable Long id) {
        return ResponseEntity.ok(demoService.deleteDemo(id));
    }

}
