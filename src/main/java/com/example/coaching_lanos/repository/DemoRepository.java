package com.example.coaching_lanos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.coaching_lanos.model.Demo;

@Repository
public interface DemoRepository extends JpaRepository<Demo,Long> {

} 
