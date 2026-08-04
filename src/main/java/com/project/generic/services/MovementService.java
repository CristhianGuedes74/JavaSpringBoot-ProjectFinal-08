package com.project.generic.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.project.generic.models.CountAccount;
import com.project.generic.models.Movement;
import com.project.generic.models.Seat;
import com.project.generic.models.DTOs.MovementRequest;
import com.project.generic.models.DTOs.MovementResponse;
import com.project.generic.models.DTOs.ToMapper;
import com.project.generic.repositories.CountAccountRepository;
import com.project.generic.repositories.MovementRepository;
import com.project.generic.repositories.SeatRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovementService {
  private final MovementRepository movementRepository;
  private final SeatRepository seatRepository;
  private final CountAccountRepository countAccountRepository;

  public MovementResponse createMovement(MovementRequest request) {
    Seat seat = seatRepository.findById(request.seatId())
      .orElseThrow(() -> new RuntimeException("Asiento no encontrado"));

    CountAccount countAccount = countAccountRepository.findByName(request.countAccountName())
      .orElseThrow(() -> new RuntimeException("Cuenta contable no encontrada"));

    Movement movement = Movement.builder()
      .seat(seat)
      .countAccount(countAccount)
      .debit(request.debit())
      .credit(request.credit())
      .descripcion(request.descripcion())
    .build();

    return ToMapper.toMovementResponse(movementRepository.save(movement));
  }

  public List<MovementResponse> getMovementsBySeatId(Long seatId) {
    Seat seat = seatRepository.findById(seatId)
      .orElseThrow(() -> new RuntimeException("Asiento no encontrado"));

    List<Movement> movements = movementRepository.findBySeat(seat);

    return movements.stream()
      .map(ToMapper::toMovementResponse)
      .toList();
  }
}
