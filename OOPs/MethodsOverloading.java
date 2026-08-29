 class calculator {
    // Method 1: 2 integer parameters
    int mul(int a, int b) {
        return a * b;
    }
    // Method 2: 3 integer parameters
    // Same method name, but parameters different
    int mul(int a, int b, int c) {
        return a * b * c;
    }
    // Method 3: 2 double parameters
    // Again same method name, but parameter type is different
    double mul(double a, double b) {
        return a * b;
    }
}
public class MethodsOverloading {

    public static void main(String[] args) {
        calculator multiplier = new calculator();
        // Java 2 arguments dekhkar mul(int, int) choose karega
        System.out.println(multiplier.mul(5, 10));
        // Java 3 arguments dekhkar mul(int, int, int) choose karega
        System.out.println(multiplier.mul(5, 2, 10));
        // Java double arguments dekhkar mul(double, double) choose karega
        System.out.println(multiplier.mul(2.5, 4.0));
    }
}
