
public class Calculator {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double divide(int a, int b) {
        return (double) a / b;
    }

    public static void main(String[] args) {

        System.out.println("Addition = " + add(10, 5));
        System.out.println("Subtraction = " + subtract(10, 5));
        System.out.println("Multiplication = " + multiply(10, 5));
        System.out.println("Division = " + divide(10, 5));

        assert add(10, 5) == 15;
        assert subtract(10, 5) == 5;
        assert multiply(10, 5) == 50;
        assert divide(10, 5) == 2.0;
        assert add(-5, 5) == 0;

        System.out.println("All test cases passed!");
    }
}
