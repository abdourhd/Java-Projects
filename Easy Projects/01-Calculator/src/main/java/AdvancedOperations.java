public class AdvancedOperations {
    public static double power(double a, double b) {
        if(a == 0 && b == 0) {
            throw new ArithmeticException("Zero to power of zero!");
        }
        return Math.pow(a, b);
    }

    public static double square(double a) {
        return a * a;
    }

    public static double cube(double a) {
        return a * a * a;
    }

    public static double squareRoot(double a) {
        if(a < 0) {
            throw new ArithmeticException("Negative square root!");
        }
        return Math.sqrt(a);
    }

    public static double absoluteValue(double a) {
        return Math.abs(a);
    }

    public static double factorial(double a) {
        if(a != Double.valueOf(a).intValue()) {
            throw new ArithmeticException("Decimal factorial!");
        }

        if (a < 0) {
            throw new ArithmeticException("Negative factorial!");
        } else if (a > 20) {
            throw new IllegalArgumentException("Number too large!");
        }

        double result = 1;
        for (int i = 2; i <= a; i++) {
            result *= i;
        }
        return result;
    }

    public static double exponential(double a) {
        return Math.exp(a);
    }

    public static double logarithm(double a) {
        if(a <= 0) {
            throw new ArithmeticException("Negative logarithm!");
        }
        return Math.log(a);
    }

    public static double GCD(double a, double b) {
        if(a != Double.valueOf(a).intValue() || b != Double.valueOf(b).intValue()) {
            throw new ArithmeticException("Decimal numbers!");
        }

        if(a < 0 || b < 0) {
            throw new ArithmeticException("Negative numbers!");
        }

        while (b != 0) {
            double temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static double LCM(double a, double b) {
        if(a != Double.valueOf(a).intValue() || b != Double.valueOf(b).intValue()) {
            throw new ArithmeticException("Decimal numbers!");
        }

        if(a < 0 || b < 0) {
            throw new ArithmeticException("Negative numbers!");
        }

        return (a * b) / GCD(a, b);
    }

    public static double permutation(double a, double b) {
        if(a != Double.valueOf(a).intValue() || b != Double.valueOf(b).intValue()) {
            throw new ArithmeticException("Decimal permutation!");
        }

        if(a < 0 || b < 0 || a < b) {
            throw new ArithmeticException("Negative permutation!");
        }

        b = factorial(a - b);
        a = factorial(a);

        return a / b;
    }

    public static double combination(double a, double b) {
        if(a != Double.valueOf(a).intValue() || b != Double.valueOf(b).intValue()) {
            throw new ArithmeticException("Decimal combination!");
        }

        if(a < 0 || b < 0 || a < b) {
            throw new ArithmeticException("Negative Combination!");
        }

        b = factorial(a - b) * factorial(b);
        a = factorial(a);

        return a / b;
    }
}
