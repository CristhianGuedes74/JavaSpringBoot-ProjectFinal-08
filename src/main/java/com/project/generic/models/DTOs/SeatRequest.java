package com.project.generic.models.DTOs;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotNull;

public record SeatRequest(
  @NotNull(message = "Departamento es obligatorio")
  String departmentName,

  @Length(max = 200, message = "La descripción no puede tener más de 200 caracteres")
  String description
) {}
