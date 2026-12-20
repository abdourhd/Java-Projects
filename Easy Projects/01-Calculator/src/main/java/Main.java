import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.println("==================================");
        System.out.println("         JAVA CALCULATOR");
        System.out.println("==================================");
        while (true) {
            System.out.println("\nEnter an operation.");
            System.out.println("Enter Z to show operations.");
            System.out.println("Enter X to quit.");

            System.out.print("\nOperator: ");
            String operation = scanner.nextLine().trim();

            if (operation.equalsIgnoreCase("z")) {
                System.out.println("\n=== Operations ===");
                System.out.println("\nBasic:\n+: Addition\n-: Substraction\n*: Multiplication\n/: Division\n%: Modulus");
                System.out.println("\nAdvanced:\n^: Power\n2: Square power\n3: Cubic power\nr: Square root\n!: Factorial\n|: Absolute value\nP: Permutation\nC: Combination");
                continue;
            }

            if (operation.equalsIgnoreCase("x")) {
                System.out.println("\nGoodbye!");
                break;
            }

            if (operation.length() != 1 || "+-*/%^!|23rPC".indexOf(operation.charAt(0)) == -1) {
                System.out.println("Invalid operator!");
                continue;
            }

            char operator = operation.charAt(0);

            if("!|23r".indexOf(operation.charAt(0)) != -1) {
                try{
                    System.out.print("\nEnter a number: ");
                    double num = Double.parseDouble(scanner.nextLine().trim());

                    double result = calculator.calculate1(num, operator);

                    System.out.println("\nResult: " + result);
                } catch (ArithmeticException | IllegalArgumentException e) {
                    System.out.println("\nError: " + e.getMessage());
                }
            }

            if("+-*/%^PC".indexOf(operation.charAt(0)) != -1) {
                try{
                    System.out.print("\nEnter the first number: ");
                    double num1 = Double.parseDouble(scanner.nextLine().trim());

                    System.out.print("Enter the second number: ");
                    double num2 = Double.parseDouble(scanner.nextLine().trim());

                    double result = calculator.calculate2(num1, num2, operator);

                    System.out.println("\nResult: " + result);
                } catch (ArithmeticException | IllegalArgumentException e) {
                    System.out.println("\nError: " + e.getMessage());
                }
            }
        }

        scanner.close();
    }
}