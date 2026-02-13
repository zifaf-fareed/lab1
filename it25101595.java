public class Calculator {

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

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Calculate (3 * 4 + 5 * 7)^2 using the methods
        int term1 = calc.multiply(3, 4); // 12
        int term2 = calc.multiply(5, 7); // 35
        int sum = calc.add(term1, term2); // 47
        int result = calc.square(sum); // 2209

        System.out.println("The result of the expression (3 * 4 + 5 * 7)^2 is: " + result);
    }
}


public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // (4 + 7)
        int sumA = calc.add(4, 7); 
        // (8 + 3)
        int sumB = calc.add(8, 3); 
        
        // (4 + 7)^2
        int squareA = calc.square(sumA); 
        // (8 + 3)^2
        int squareB = calc.square(sumB); 
        
        // Final result: (4 + 7)^2 + (8 + 3)^2
        int finalResult = calc.add(squareA, squareB);

        System.out.println("The result of (4+7)^2 + (8+3)^2 is: " + finalResult);
    }
}
