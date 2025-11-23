package com.example.coaching_lanos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.coaching_lanos.model.Registration;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration,Long> {

}
