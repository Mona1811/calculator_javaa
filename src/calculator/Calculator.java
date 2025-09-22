package calculator;

import java.util.Scanner;

public class Calculator {

    // Method for addition
    public static double add(double a, double b) {
        return a + b;
    }

    // Method for subtraction
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Method for multiplication
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Method for division
    public static double divide(double a, double b) {
        if (b != 0)
            return a / b;
        else {
            System.out.println("Error: Division by zero!");
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double num1, num2, result;
        char operator;
        String choice = null;

        System.out.println("Welcome to the Console Calculator!");

        do {
            // Get first number
            System.out.print("Enter first number: ");
            num1 = scanner.nextDouble();

            // Get operator
            System.out.print("Enter operator (+, -, *, /): ");
            operator = scanner.next().charAt(0);

            // Get second number
            System.out.print("Enter second number: ");
            num2 = scanner.nextDouble();

            // Perform calculation
            switch (operator) {
                case '+': result = add(num1, num2); break;
                case '-': result = subtract(num1, num2); break;
                case '*': result = multiply(num1, num2); break;
                case '/': result = divide(num1, num2); break;
                default:
                    System.out.println("Invalid operator!");
                    continue; // skip printing result
            }

            // Print result
            System.out.println("Result: " + result);

            // Ask if user wants to continue
            System.out.print("Do you want to continue? (yes/no): ");
            choice = scanner.next();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("Thank you for using the calculator!");
        scanner.close();
    }
}
