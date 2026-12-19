import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.println("============================");
        System.out.println("      JAVA CALCULATOR");
        System.out.println("============================");
        try{
            System.out.print("\nEnter the first number: ");
            double num1 = scanner.nextDouble();
            System.out.print("Enter the operation: ");
            String operation = scanner.next().trim();
            System.out.print("Enter the second number: ");
            double num2 = scanner.nextDouble();

            char operator = operation.charAt(0);
            double result = calculator.calculate(num1, num2, operator);
            System.out.print("\nResult: " + result);
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }

        scanner.close();
    }
}
