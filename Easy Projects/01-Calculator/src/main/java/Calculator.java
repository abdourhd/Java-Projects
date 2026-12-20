public class Calculator {
    public double calculate1(double a, char operator) {
        return switch (operator) {
            case '!'-> AdvancedOperations.factorial(a);
            case '|'-> AdvancedOperations.absoluteValue(a);
            case '2'-> AdvancedOperations.square(a);
            case '3'-> AdvancedOperations.cube(a);
            case 'r'-> AdvancedOperations.squareRoot(a);
            case 'e'-> AdvancedOperations.exponential(a);
            case 'l'-> AdvancedOperations.logarithm(a);
            case 's'-> TrigonometricOperations.sine(a);
            case 'c'-> TrigonometricOperations.cosine(a);
            case 't'-> TrigonometricOperations.tangent(a);
            case 'u'-> TrigonometricOperations.secant(a);
            case 'v'-> TrigonometricOperations.cosecant(a);
            case 'w'-> TrigonometricOperations.cotangent(a);
            case 'S'-> TrigonometricOperations.arcsine(a);
            case 'C'-> TrigonometricOperations.arccosine(a);
            case 'T'-> TrigonometricOperations.arctangent(a);
            case 'U'-> TrigonometricOperations.arcsecant(a);
            case 'V'-> TrigonometricOperations.arccosecant(a);
            case 'W'-> TrigonometricOperations.arccotangent(a);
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
            case 'G'-> AdvancedOperations.GCD(a, b);
            case 'L'-> AdvancedOperations.LCM(a, b);
            case 'P'-> AdvancedOperations.permutation(a, b);
            case 'K'-> AdvancedOperations.combination(a, b);
            default -> throw new IllegalArgumentException(
                    "Invalid operator: " + operator
            );
        };
    }

}
