// 5. Write a Java program to check numbers entered by the user until 0 is entered; use break to stop the loop when 0 is entered.
import java.util.Scanner;

class Program5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // creating Scanner object for user input
        int num;

        System.out.println("Enter numbers to check Even/Odd (enter 0 to stop):");

        // loop that runs until 0 is entered
        while (true) {
            System.out.print("Enter a number: ");
            num = sc.nextInt(); // reading number from user

            if (num == 0) { // checking stop condition
                System.out.println("0 entered. Stopping the loop.");
                break; // exiting the loop
            }

            // checking if the entered number is even or odd
            if (num % 2 == 0) {
                System.out.println(num + " is Even.");
            } else {
                System.out.println(num + " is Odd.");
            }
        }
    }
}
/* output
Enter numbers to check Even/Odd (enter 0 to stop):
Enter a number: 7
7 is Odd.
Enter a number: 12
12 is Even.
Enter a number: 0
0 entered. Stopping the loop.
*/