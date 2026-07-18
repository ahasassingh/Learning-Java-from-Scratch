public class Calculator {
    // Static variable shared by all objects - counts total calculations
    static int calculationCount = 0;
 
    // Overloaded method 1: adds two integers
    int add(int a, int b) {
        calculationCount++;
        return a + b;
    }
 
    // Overloaded method 2: adds two decimal numbers
    double add(double a, double b) {
        calculationCount++;
        return a + b;
    }
 
    // Overloaded method 3: adds three integers
    int add(int a, int b, int c) {
        calculationCount++;
        return a + b + c;
    }
 
    public static void main(String[] args) {
        Calculator calc = new Calculator();
 
        int sum1 = calc.add(10, 20);
        System.out.println("Sum of two integers (10 + 20): " + sum1);
 
        double sum2 = calc.add(10.5, 20.3);
        System.out.println("Sum of two decimals (10.5 + 20.3): " + sum2);
 
        int sum3 = calc.add(5, 10, 15);
        System.out.println("Sum of three integers (5 + 10 + 15): " + sum3);
 
        System.out.println("Total calculations performed: " + Calculator.calculationCount);
    }
}
