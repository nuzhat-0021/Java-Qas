// 1. Write a Java program with a method that accepts two integers and returns their sum.
import java.util.Scanner;

class Program1 {
    // method to calculate and return the sum of two integers
    static int findSum(int a, int b) {
        return a + b;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // creating Scanner object for user input

        System.out.print("Enter first integer: ");
        int num1 = sc.nextInt(); // reading first integer

        System.out.print("Enter second integer: ");
        int num2 = sc.nextInt(); // reading second integer

        int result = findSum(num1, num2); // calling the method
        System.out.println("Sum: " + result);
    }
}
/* output
Enter first integer: 15
Enter second integer: 25
Sum: 40
*/