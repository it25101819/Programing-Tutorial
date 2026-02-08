// Calculator class with add, multiply, and square methods
class Calculator {

    // Method to add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Method to multiply two integers
    public int multiply(int a, int b) {
        return a * b;
    }

    // Method to square an integer
    public int square(int a) {
        return a * a;
    }
}

// Main class to test Calculator methods
public class Lab01Question05 {
    public static void main(String[] args) {
        // Create object of Calculator class
        Calculator calc = new Calculator();

        // Expression 1: (3*4 + 5*7)^2
        int part1 = calc.multiply(3, 4); // 3*4 = 12
        int part2 = calc.multiply(5, 7); // 5*7 = 35
        int sum1 = calc.add(part1, part2); // 12 + 35 = 47
        int result1 = calc.square(sum1); // 47^2 = 2209
        System.out.println("(3*4 + 5*7)^2 = " + result1);

        // Expression 2: (4 + 7)^2 + (8 + 3)^2
        int sum2 = calc.add(4, 7); // 4 + 7 = 11
        int sum3 = calc.add(8, 3); // 8 + 3 = 11
        int result2 = calc.add(calc.square(sum2), calc.square(sum3)); // 11^2 + 11^2 = 242
        System.out.println("(4 + 7)^2 + (8 + 3)^2 = " + result2);
    }
}
