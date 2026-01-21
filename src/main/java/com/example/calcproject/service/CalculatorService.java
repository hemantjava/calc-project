package com.example.calcproject.service;

import java.lang.String;
import java.lang.IllegalArgumentException;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {


    public double calculate(double a, double b, String operation) {
        return switch (operation) {
            case "add" -> a + b;
            case "subtract" -> a - b;
            case "multiply" -> a * b;
            case "modulo" -> a % b;
            case "divide" -> {
                if (b == 0) {
                    throw new IllegalArgumentException("Cannot divide by zero");
                }
                yield a / b;
            }
            default -> throw new IllegalArgumentException("Unknown operation: " + operation);
        };
    }
}
