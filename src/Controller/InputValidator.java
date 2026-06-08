package Controller;
import java.util.Scanner;
import java.util.InputMismatchException;

public class InputValidator {
    private final Scanner scanner = new Scanner(System.in);


    public double getValidNumber(String input) {
        while (true) {
            try {
                System.out.print(input);
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input. Please enter a valid number.");
                scanner.next();
            }
        }
    }



    public String getValidOperator() {
        while (true) {
            System.out.print("Enter operator ( +, -, *, / ): ");
            String operator = scanner.next();
            if (operator.equals("+") || operator.equals("-") || operator.equals("*") || operator.equals("/")) {
                return operator;
            }
            System.out.println("Error: Unsupported operator. Please try again.");
        }
    }
}