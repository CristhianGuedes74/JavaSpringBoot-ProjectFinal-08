package com.project.generic.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.generic.models.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long> {
}
