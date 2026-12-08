// 1. Write a Java program to accept a number and check whether it is positive, negative, or zero using if-else.
import java.util.Scanner;

class Program1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // creating Scanner object for user input

        System.out.print("Enter a number: ");
        int num = sc.nextInt(); // reading the number from user

        // checking whether the number is positive, negative, or zero
        if (num > 0) {
            System.out.println(num + " is a Positive number.");
        } else if (num < 0) {
            System.out.println(num + " is a Negative number.");
        } else {
            System.out.println("The number is Zero.");
        }
    }
}
/* output
Enter a number: -15
-15 is a Negative number.
*/