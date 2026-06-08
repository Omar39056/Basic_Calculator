package Controller;

import Operations_package.*;

public class CalculatorEngine {
public Operation getOperation(String Operator) {
    switch (Operator){
        case "+":
            return new Addition();
        case "-":
            return new Subtraction();
        case "*":
             return new Multiplication();
        case "/":
             return new Division();
        default:
             throw new IllegalArgumentException("Error:Invalid Operator");
    }
  }
}
