import java.util.Scanner;

public class Main {
    public static double readNumber(Scanner scanner, String message) {
        while(true) {
            System.out.print(message);

            String input = scanner.nextLine().trim();

            if(input.isEmpty()) {
                System.out.println("Input cannot be empty!");
                continue;
            }

            try{
                Double number = Double.parseDouble(input);

                if(!Double.isFinite(number)) {
                    System.out.println("Please enter a finite number!");
                    continue;
                }

                return number;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Try again.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();
        CalculationHistory history = new CalculationHistory();

        System.out.println("==================================");
        System.out.println("         JAVA CALCULATOR");
        System.out.println("==================================");
        while (true) {
            System.out.println("\nEnter an operation.");
            System.out.println("Enter Z to show operations.");
            System.out.println("Enter H to show history.");
            System.out.println("Enter Q to clear history.");
            System.out.println("Enter X to quit.");

            System.out.print("\nOperator: ");
            String operation = scanner.nextLine().trim();

            if (operation.equalsIgnoreCase("z")) {
                System.out.print("\n--- Operations ---");
                System.out.println("\nBasic:\n+: Addition\n-: Substraction\n*: Multiplication\n/: Division\n%: Modulus");
                System.out.println("\nAdvanced:\n^: Power\n2: Square power\n3: Cubic power\nr: Square root\n!: Factorial\n|: Absolute value\ne: Exponential\nl: Logarithm\nG: GCD\nL: LCM\nP: Permutation\nK: Combination");
                System.out.println("\nTrigonometric:\ns: sine\nc: cosine\nt: tangent\nu: secant\nv: cosecant\nw: cotangent\nS: Arcsine\nC: Arccosine\nT: Arctangent\nU: Arcsecant\nV: Arccosecant\nW: Arccotangent");
                System.out.println("------------------");
                continue;
            }

            if (operation.equalsIgnoreCase("h")) {
                history.displayHistory();
                continue;
            }

            if (operation.equalsIgnoreCase("q")) {
                history.clearHistory();
                continue;
            }

            if (operation.equalsIgnoreCase("x")) {
                System.out.print("\nGoodbye!");
                break;
            }

            if (operation.length() != 1 || "+-*/%^!|23relGLPKsctuvwSCTUVW".indexOf(operation.charAt(0)) == -1) {
                System.out.println("Invalid operator!");
                continue;
            }

            char operator = operation.charAt(0);

            if("!|23relsctuvwSCTUVW".indexOf(operation.charAt(0)) != -1) {
                try{
                    double num = readNumber(scanner, "Enter a number: ");

                    double result = calculator.calculate1(num, operator);

                    String calculation = operator + " " + num + " = " + result;

                    System.out.println("\nResult: " + result);

                    history.addCalculation(calculation);
                } catch (ArithmeticException | IllegalArgumentException e) {
                    System.out.println("\nError: " + e.getMessage());
                }
            }

            if("+-*/%^GLPK".indexOf(operation.charAt(0)) != -1) {
                try{
                    double num1 = readNumber(scanner, "Enter the first number: ");
                    double num2 = readNumber(scanner, "Enter the second number: ");

                    double result = calculator.calculate2(num1, num2, operator);

                    String calculation = num1 + " " + operator + " " + num2 + " = " + result;

                    System.out.println("\nResult: " + result);

                    history.addCalculation(calculation);
                } catch (ArithmeticException | IllegalArgumentException e) {
                    System.out.println("\nError: " + e.getMessage());
                }
            }
        }

        scanner.close();
    }
}