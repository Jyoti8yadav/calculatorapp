package com.calculator.controller;

import com.calculator.service.CalculatorService;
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
    public String showCalculator() {
        return "calculator";
    }

    @PostMapping("/calculate")
    public String calculate(@RequestParam("num1") double num1,
                            @RequestParam("num2") double num2,
                            @RequestParam("operation") String operation,
                            Model model) {
        double result;
        String error = null;

        try {
            result = switch (operation) {
                case "add" -> calculatorService.add(num1, num2);
                case "subtract" -> calculatorService.subtract(num1, num2);
                case "multiply" -> calculatorService.multiply(num1, num2);
                case "divide" -> calculatorService.divide(num1, num2);
                default -> throw new IllegalArgumentException("Invalid operation: " + operation);
            };
        } catch (ArithmeticException | IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("num1", num1);
            model.addAttribute("num2", num2);
            return "calculator";
        }

        model.addAttribute("num1", num1);
        model.addAttribute("num2", num2);
        model.addAttribute("operation", operation);
        model.addAttribute("result", result);
        return "calculator";
    }
}
