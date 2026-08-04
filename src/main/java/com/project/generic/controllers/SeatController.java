package com.project.generic.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.generic.models.DTOs.MovementRequest;
import com.project.generic.models.DTOs.MovementResponse;
import com.project.generic.models.DTOs.SeatRequest;
import com.project.generic.models.DTOs.SeatResponse;
import com.project.generic.services.MovementService;
import com.project.generic.services.SeatService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class SeatController {
  private final SeatService seatService;
  private final MovementService movementService;

  @GetMapping("/seats")
  public ResponseEntity<List<SeatResponse>> getAllSeats() {
    List<SeatResponse> seats = seatService.getAllSeats();
    return ResponseEntity.ok(seats);
  }

  @PostMapping("/seats/create")
  public ResponseEntity<SeatResponse> createSeat(SeatRequest request) {
    SeatResponse seatResponse = seatService.createSeat(request);
    return ResponseEntity.ok(seatResponse);
  }

  @GetMapping("/seats/{seatId}/movements")
  public ResponseEntity<List<MovementResponse>> getMovementsBySeatId(@PathVariable Long seatId) {
    List<MovementResponse> movements = movementService.getMovementsBySeatId(seatId);
    return ResponseEntity.ok(movements);
  }

  @PostMapping("/seats/{seatId}/movements/create")
  public ResponseEntity<MovementResponse> createMovement(@PathVariable Long seatId, 
    MovementRequest request) {
    MovementResponse movementResponse = movementService.createMovement(request);
    return ResponseEntity.ok(movementResponse);
  }
}
