public class Calculator {
    public double calculate(double a, double b, char operator) {
        return switch (operator) {
            case '+'-> BasicOperations.add(a, b);
            case '-'-> BasicOperations.subtract(a, b);
            case '*'-> BasicOperations.multiply(a, b);
            case '/'-> BasicOperations.divide(a, b);
            case '%'-> BasicOperations.modulo(a, b);
            default -> throw new IllegalArgumentException(
                    "Invalid operator: " + operator
            );
        };
    }

}
