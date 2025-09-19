package com.example.demo.repository;

import com.example.demo.model.LoanCalculation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanCalculationRepository extends JpaRepository<LoanCalculation, Long> {
}