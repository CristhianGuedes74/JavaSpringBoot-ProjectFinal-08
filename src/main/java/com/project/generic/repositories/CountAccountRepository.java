package com.project.generic.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.generic.models.CountAccount;

public interface CountAccountRepository extends JpaRepository<CountAccount, Long> {
    Optional<CountAccount> findByName(String name);

}
