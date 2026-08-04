package com.project.generic.models.DTOs;

public record MovementResponse(
  Long id,
  String numCountAccount,
  String description,
  Double debit,
  Double credit
) {}
