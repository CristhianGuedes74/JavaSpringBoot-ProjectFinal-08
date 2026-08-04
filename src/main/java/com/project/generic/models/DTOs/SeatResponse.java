package com.project.generic.models.DTOs;

import java.time.LocalDate;
import java.util.List;

public record SeatResponse(
  Long id,
  LocalDate dateBy,
  String description,
  Long departmentId,
  String departmentName,
  double totalDebit,
  double totalCredit
  // List<MovementResponse> movements
) {}
