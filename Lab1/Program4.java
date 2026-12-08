// 4. Write a Java program that accepts two numbers from the user and displays their sum, difference, product, quotient, and remainder.
import java.util.Scanner;

class Program4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);  // creating Scanner object for user input

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();              // reading first number

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();              // reading second number

        // performing arithmetic operations
        int sum = num1 + num2;
        int difference = num1 - num2;
        int product = num1 * num2;
        int quotient = num1 / num2;
        int remainder = num1 % num2;

        // displaying the results
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
        System.out.println("Quotient: " + quotient);
        System.out.println("Remainder: " + remainder);
    }
}
/* output
Enter first number: 15
Enter second number: 4
Sum: 19
Difference: 11
Product: 60
Quotient: 3
Remainder: 3
*/