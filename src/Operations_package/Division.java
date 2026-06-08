package Operations_package;

public class Division implements Operation{
    @Override
    public double execute(double num1, double num2) {
        if (num2 == 0) {
            throw new ArithmeticException("Error:Division by zero");
        }
        return  num1/num2;
    }
}
