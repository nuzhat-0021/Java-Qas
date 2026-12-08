// 5. Write a Java program to reverse a number entered by the user using a loop.
import java.util.Scanner;

class Program5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // creating Scanner object for user input

        System.out.print("Enter a number to reverse: ");
        int num = sc.nextInt(); // reading the number from user

        int reverse = 0; // variable to store the reversed number

        // loop to extract digits and form the reversed number
        while (num != 0) {
            int digit = num % 10;           // extracting the last digit
            reverse = reverse * 10 + digit; // appending digit to reverse
            num = num / 10;                 // removing the last digit
        }

        // displaying the reversed number
        System.out.println("Reversed Number: " + reverse);
    }
}
/* output
Enter a number to reverse: 1234
Reversed Number: 4321
*/