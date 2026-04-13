package com.example.calculator.controller;

import com.example.calculator.service.CalculatorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/")
    public String showCalculator(Model model) {
        model.addAttribute("result", null);
        model.addAttribute("error", null);
        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(
            @RequestParam("a") double a,
            @RequestParam("b") double b,
            @RequestParam("operation") String operation,
            Model model
    ) {
        try {
            double result = switch (operation) {
                case "add" -> calculatorService.add(a, b);
                case "subtract" -> calculatorService.subtract(a, b);
                case "multiply" -> calculatorService.multiply(a, b);
                case "divide" -> calculatorService.divide(a, b);
                default -> throw new IllegalArgumentException("Unsupported operation");
            };
            model.addAttribute("result", result);
            model.addAttribute("error", null);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("result", null);
            model.addAttribute("error", ex.getMessage());
        }
        model.addAttribute("a", a);
        model.addAttribute("b", b);
        model.addAttribute("operation", operation);
        return "index";
    }
}
