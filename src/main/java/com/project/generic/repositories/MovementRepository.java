package com.project.generic.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.generic.models.Movement;
import com.project.generic.models.Seat;

public interface MovementRepository extends JpaRepository<Movement, Long> {

  List<Movement> findBySeat(Seat seat);
}
