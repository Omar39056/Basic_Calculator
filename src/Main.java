import java.util.Scanner;
import Controller.*;
import Operations_package.*;
public class Main {
    public static void main(String[] args) {
        InputValidator validator = new InputValidator();
        CalculatorEngine engine = new CalculatorEngine();
        Scanner exitScanner = new Scanner(System.in);

        System.out.println("=== Welcome to The Calculator ===");
        while (true) {
            double num1 = validator.getValidNumber("Enter first number: ");
            String operator = validator.getValidOperator();
            double num2 = validator.getValidNumber("Enter second number: ");
            try {
                Operation operation = engine.getOperation(operator);
                double result = operation.execute(num1, num2);
                System.out.println("Result: " + num1 + " " + operator + " " + num2 + " = " + result);

            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.print("\nDo you want to perform another calculation? (yes/no): ");
            String choice = exitScanner.next().trim().toLowerCase();
            if (choice.equals("no") || choice.equals("n")) {
                System.out.println("Goodbye!");
                break;
            }
            System.out.println("---------------------------------------");
        }
    }
}