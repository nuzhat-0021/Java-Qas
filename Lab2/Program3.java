// 3. Write a Java program to calculate the sum of the first n natural numbers, where n is entered by the user.
import java.util.Scanner;

class Program3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // creating Scanner object for user input

        System.out.print("Enter a positive integer (n): ");
        int n = sc.nextInt(); // reading value of n

        int sum = 0; // variable to store the sum

        // loop to add numbers from 1 to n
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }

        // displaying the result
        System.out.println("Sum of first " + n + " natural numbers: " + sum);
    }
}
/* output
Enter a positive integer (n): 10
Sum of first 10 natural numbers: 55
*/