import java.util.Scanner;

/*
 Task 2: Variables, Data Types & Console Input
 Demonstrates primitive data types, scanner input,
 arithmetic operations, type casting, and variable scope.
*/

public class CalculatorApp {

    // static variable
    static String appName = "Console Calculator";

    // instance variable
    int instanceValue = 10;

    public static void main(String[] args) {

        // local variables (primitive data types)
        byte b = 10;          // 1 byte
        short s = 100;        // 2 bytes
        int i = 1000;         // 4 bytes
        long l = 10000L;      // 8 bytes
        float f = 10.5f;      // 4 bytes
        double d = 20.99;     // 8 bytes
        char c = 'A';         // 2 bytes
        boolean flag = true;  // 1 bit

        System.out.println("=== " + appName + " ===");

        // Scanner for user input
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // arithmetic operations
        int sum = num1 + num2;
        int diff = num1 - num2;
        int mul = num1 * num2;

        double div = 0;
        if (num2 != 0) {
            div = (double) num1 / num2; // type casting
        } else {
            System.out.println("Division by zero not allowed");
        }

        // formatted output
        System.out.printf("Sum = %d%n", sum);
        System.out.printf("Difference = %d%n", diff);
        System.out.printf("Multiplication = %d%n", mul);
        System.out.printf("Division = %.2f%n", div);

        sc.close();
    }
}
