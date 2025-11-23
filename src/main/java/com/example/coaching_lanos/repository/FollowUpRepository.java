package com.example.coaching_lanos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.coaching_lanos.model.FollowUp;

@Repository
public interface FollowUpRepository extends JpaRepository<FollowUp,Long>{

}
