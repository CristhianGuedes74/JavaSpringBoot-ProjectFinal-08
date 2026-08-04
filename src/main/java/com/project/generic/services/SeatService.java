package com.project.generic.services;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.project.generic.models.Department;
import com.project.generic.models.Seat;
import com.project.generic.models.DTOs.SeatRequest;
import com.project.generic.models.DTOs.SeatResponse;
import com.project.generic.models.DTOs.ToMapper;
import com.project.generic.repositories.DepartmentRepository;
import com.project.generic.repositories.SeatRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SeatService {
  private final SeatRepository seatRepository;
  private final DepartmentRepository departmentRepository;
  private final MovementService movementService;

  public SeatResponse createSeat(SeatRequest request) {
    Department department = departmentRepository.findByName(request.departmentName())
      .orElseThrow(() -> new RuntimeException("Department not found"));
    
    Seat seat = Seat.builder()
      .dateBy(LocalDate.now())
      .department(department)
      .description(request.description())
    .build();

    return ToMapper.toSeatResponse(seatRepository.save(seat));
  }
}
