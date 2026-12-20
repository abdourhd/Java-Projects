public class TrigonometricOperations {
    public static double sine(double a) {
        return Math.sin(a);
    }

    public static double cosine(double a) {
        return Math.cos(a);
    }

    public static double tangent(double a) {
        if(a % (Math.PI) == (Math.PI / 2)) {
            throw new ArithmeticException("Tangent error!");
        }
        return Math.tan(a);
    }

    public static double secant(double a) {
        if(a % (Math.PI) == (Math.PI / 2)) {
            throw new ArithmeticException("Secant error!");
        }

        return 1 / Math.cos(a);
    }

    public static double cosecant(double a) {
        if(a % (Math.PI) == 0) {
            throw new ArithmeticException("Cosecant error!");
        }

        return 1 / Math.sin(a);
    }

    public static double cotangent(double a) {
        if(a % (Math.PI) == 0) {
            throw new ArithmeticException("Cotangent error!");
        }

        return Math.cos(a) / Math.sin(a);
    }

    public static double arcsine(double a) {
        if(a < -1 || a > 1) {
            throw new ArithmeticException("Arcsine error!");
        }

        return Math.asin(a);
    }

    public static double arccosine(double a) {
        if(a < -1 || a > 1) {
            throw new ArithmeticException("Arccosine error!");
        }

        return Math.acos(a);
    }

    public static double arctangent(double a) {
        return Math.atan(a);
    }

    public static double arcsecant(double a) {
        if(a > -1 && a < 1) {
            throw new ArithmeticException("Arcsecant error!");
        }

        return Math.acos(1 / a);
    }

    public static double arccosecant(double a) {
        if(a > -1 && a < 1) {
            throw new ArithmeticException("Arccosecant error!");
        }

        return Math.asin(1 / a);
    }

    public static double arccotangent(double a) {
        return ((Math.PI)/2 - Math.atan(a));
    }
}