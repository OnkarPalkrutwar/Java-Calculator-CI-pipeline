public class Main {

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        double a = 12.0;
        double b = 4.0;

        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Addition: " + calc.add(a, b));
        System.out.println("Subtraction: " + calc.subtract(a, b));
        System.out.println("Multiplication: " + calc.multiply(a, b));
        System.out.println("Division: " + calc.divide(a, b));
    }
}
