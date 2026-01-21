package com.example.calcproject.controller;

import com.example.calcproject.service.CalculatorService;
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

    @GetMapping({"/", "/index"})
    public String index() {
        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(
            @RequestParam(name = "a") double a,
            @RequestParam(name = "b") double b,
            @RequestParam(name = "operation") String operation,
            Model model) {
        try {
            double result = calculatorService.calculate(a, b, operation);
            model.addAttribute("a", a);
            model.addAttribute("b", b);
            model.addAttribute("operation", operation);
            model.addAttribute("result", result);
            model.addAttribute("showResult", true);
            return "index"; // show result on the same page
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("showResult", false);
            return "index";
        }
    }
}
