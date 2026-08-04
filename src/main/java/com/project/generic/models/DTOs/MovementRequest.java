package com.project.generic.models.DTOs;

public record MovementRequest(
  Long seatId,
  String countAccountName,
  String descripcion,
  Double debit,
  Double credit
) {}
