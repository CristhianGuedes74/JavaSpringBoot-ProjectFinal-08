package com.project.generic.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.generic.models.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
  Optional<Department> findByName(String name);
}
