package com.krd.calculator_backend;
import org.springframework.stereotype.Service;

@Service 
public class CalculatorService {
    
    public String Calculate(double num1, double num2, String operator) {
        double result = 0;

        switch (operator.trim()) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 == 0) {
                    return "Error: Cannot divide by zero.";
                }
                result = num1 / num2;
                break;
            default:
                return "Invalid operator";
        }
        if (result == (long) result) {
            return String.valueOf((long) result);
        } else {
            return String.valueOf(result);
        }
    }
};