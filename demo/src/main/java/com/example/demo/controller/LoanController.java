package com.example.demo.controller;

import com.example.demo.model.LoanCalculation;
import com.example.demo.repository.LoanCalculationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoanController {

    @Autowired
    private LoanCalculationRepository repository;

    @GetMapping("/calculator")
    public String showCalculator(Model model) {
        model.addAttribute("loan", new LoanCalculation());
        return "calculator";
    }

    @PostMapping("/calculator")
    public String calculateLoan(LoanCalculation loan, Model model) {
        // Простой расчет ежемесячного платежа
        double monthlyRate = loan.getInterestRate() / 100 / 12;
        double monthlyPayment = loan.getAmount() * monthlyRate / (1 - Math.pow(1 + monthlyRate, -loan.getTerm()));
        loan.setMonthlyPayment(monthlyPayment);
        loan.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
        repository.save(loan);
        model.addAttribute("result", monthlyPayment);
        model.addAttribute("loan", loan);
        return "calculator";
    }
}