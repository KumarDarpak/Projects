package com.krd.calculator_backend;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController 
@CrossOrigin(origins = "http://localhost/5173")

public class calculatorController {
    private final CalculatorService calculatorService;

    public calculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @PostMapping("/calculate")
    public Map<String, String> handCalcualtion(@RequestBody Map<String, String> requestData) {
        try {
            double num1 = Double.parseDouble(requestData.get("num1"));
            double num2 = Double.parseDouble(requestData.get("num2"));
            String operator = requestData.get("operator");

            String answer = calculatorService.Calculate(num1, num2, operator);
            
            return Map.of("result", answer);
        } catch (NumberFormatException e){
            return Map.of("result", "Invalid Number Entered");
        }
    }
    
}