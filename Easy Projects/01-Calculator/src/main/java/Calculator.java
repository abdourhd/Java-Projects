public class Calculator {
    public double calculate1(double a, char operator) {
        return switch (operator) {
            case '!'-> AdvancedOperations.factorial(a);
            case '|'-> AdvancedOperations.absoluteValue(a);
            case '2'-> AdvancedOperations.square(a);
            case '3'-> AdvancedOperations.cube(a);
            case 'r'-> AdvancedOperations.squareRoot(a);
            default -> throw new IllegalArgumentException(
                    "Invalid operator: " + operator
            );
        };
    }

    public double calculate2(double a, double b, char operator) {
        return switch (operator) {
            case '+'-> BasicOperations.add(a, b);
            case '-'-> BasicOperations.subtract(a, b);
            case '*'-> BasicOperations.multiply(a, b);
            case '/'-> BasicOperations.divide(a, b);
            case '%'-> BasicOperations.modulo(a, b);
            case '^'-> AdvancedOperations.power(a, b);
            case 'P'-> AdvancedOperations.permutation(a, b);
            case 'C'-> AdvancedOperations.combination(a, b);
            default -> throw new IllegalArgumentException(
                    "Invalid operator: " + operator
            );
        };
    }

}
