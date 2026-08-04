package com.project.generic.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.generic.models.Movement;

public interface MovementRepository extends JpaRepository<Movement, Long> {
  
}
