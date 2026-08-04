package com.project.generic.models.DTOs;

import com.project.generic.models.Movement;
import com.project.generic.models.Seat;

public class ToMapper {
  public static SeatResponse toSeatResponse(Seat seat) {
    return new SeatResponse(
      seat.getId(),
      seat.getDateBy(),
      seat.getDescription(),
      seat.getDepartment().getId(),
      seat.getDepartment().getName(),
      // calcular el total de debit y credit sumando los movimientos asociados al asiento (teniendo encuenta que son doubles ahora)
      seat.getMovements().stream().mapToDouble(Movement::getDebit).sum(),
      seat.getMovements().stream().mapToDouble(Movement::getCredit).sum()
    );
  }

  public static MovementResponse toMovementResponse(Movement movement) {
    return new MovementResponse(
      movement.getId(),
      movement.getCountAccount().getName(),
      movement.getDescripcion(),
      movement.getDebit(),
      movement.getCredit()
    );
  }
}
