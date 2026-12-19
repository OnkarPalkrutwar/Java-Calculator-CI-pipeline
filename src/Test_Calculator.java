public class Test_Calculator {

    private static int passed = 0;
    private static int failed = 0;

    private static void assertEquals(String testName, double expected, double actual) {
        double epsilon = 1e-9;
        if (Math.abs(expected - actual) <= epsilon) {
            passed++;
            System.out.println("PASS: " + testName);
        } else {
            failed++;
            System.err.println("FAIL: " + testName + " (expected " + expected + ", got " + actual + ")");
        }
    }

    private static void testAdd(Calculator calc) {
        assertEquals("add positive numbers", 8.0, calc.add(5.0, 3.0));
        assertEquals("add negative numbers", -8.0, calc.add(-5.0, -3.0));
        assertEquals("add with zero", 5.0, calc.add(5.0, 0.0));
        assertEquals("add decimals", 4.0, calc.add(1.5, 2.5));
    }

    private static void testSubtract(Calculator calc) {
        assertEquals("subtract positive numbers", 2.0, calc.subtract(5.0, 3.0));
        assertEquals("subtract resulting in negative", -2.0, calc.subtract(3.0, 5.0));
        assertEquals("subtract negative numbers", -2.0, calc.subtract(-5.0, -3.0));
        assertEquals("subtract zero", 5.0, calc.subtract(5.0, 0.0));
    }

    private static void testMultiply(Calculator calc) {
        assertEquals("multiply positive numbers", 15.0, calc.multiply(5.0, 3.0));
        assertEquals("multiply by zero", 0.0, calc.multiply(5.0, 0.0));
        assertEquals("multiply negative numbers", 15.0, calc.multiply(-5.0, -3.0));
        assertEquals("multiply mixed signs", -15.0, calc.multiply(-5.0, 3.0));
    }

    private static void testDivide(Calculator calc) {
        assertEquals("divide positive numbers", 3.0, calc.divide(12.0, 4.0));
        assertEquals("divide negative numbers", 3.0, calc.divide(-12.0, -4.0));
        assertEquals("divide mixed signs", -3.0, calc.divide(-12.0, 4.0));
        assertEquals("divide decimals", 2.5, calc.divide(5.0, 2.0));
    }

    private static void testDivideByZero(Calculator calc) {
        try {
            calc.divide(10.0, 0.0);
            failed++;
            System.err.println("FAIL: divide by zero (expected IllegalArgumentException)");
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("PASS: divide by zero");
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        testAdd(calc);
        testSubtract(calc);
        testMultiply(calc);
        testDivide(calc);
        testDivideByZero(calc);

        System.out.println("\nResults: " + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }
}
