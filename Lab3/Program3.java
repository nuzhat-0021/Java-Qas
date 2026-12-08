// 3. Write a Java program to create a simple calculator using switch-case.
import java.util.Scanner;

class Program3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // creating Scanner object for user input

        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble(); // reading first number

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble(); // reading second number

        System.out.print("Enter an operator (+, -, *, /): ");
        char operator = sc.next().charAt(0); // reading operator symbol

        double result;

        // performing calculation based on the selected operator
        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println("Result: " + result);
                break;
            case '-':
                result = num1 - num2;
                System.out.println("Result: " + result);
                break;
            case '*':
                result = num1 * num2;
                System.out.println("Result: " + result);
                break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Result: " + result);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Invalid operator entered.");
        }
    }
}
/* output
Enter first number: 12
Enter second number: 4
Enter an operator (+, -, *, /): *
Result: 48.0
*/