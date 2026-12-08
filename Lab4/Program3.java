// 3. Write a Java program with a method that accepts a number and returns its factorial.
import java.util.Scanner;

class Program3 {
    // method to calculate and return the factorial of a number
    static long findFactorial(int num) {
        long fact = 1; // variable to store factorial result

        for (int i = 1; i <= num; i++) {
            fact = fact * i;
        }
        return fact;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // creating Scanner object for user input

        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt(); // reading number from user

        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long result = findFactorial(number); // calling the method
            System.out.println("Factorial of " + number + " is: " + result);
        }
    }
}
/* output
Enter a positive integer: 5
Factorial of 5 is: 120
*/