import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.println("==================================");
        System.out.println("         JAVA CALCULATOR");
        System.out.println("==================================");
        while (true) {
            System.out.println("\nEnter an operation (+, -, *, /, %)");
            System.out.println("Enter X to quit.");

            System.out.print("\nOperator: ");
            String operation = scanner.nextLine().trim();

            if (operation.equalsIgnoreCase("x")) {
                System.out.println("\nGoodbye!");
                break;
            }

            if (operation.length() != 1 || "+-*/%".indexOf(operation.charAt(0)) == -1) {
                System.out.println("Invalid operator!");
                continue;
            }

            char operator = operation.charAt(0);

            try{
                System.out.print("\nEnter the first number: ");
                double num1 = Double.parseDouble(scanner.nextLine().trim());

                System.out.print("Enter the second number: ");
                double num2 = Double.parseDouble(scanner.nextLine().trim());

                double result = calculator.calculate(num1, num2, operator);

                System.out.println("\nResult: " + result);
            } catch (ArithmeticException | IllegalArgumentException e) {
                System.out.println("\nError: " + e.getMessage());
            }

        }

        scanner.close();
    }
}
