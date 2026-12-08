// 4. Write a Java program to display the multiplication table of a number entered by the user.
import java.util.Scanner;

class Program4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // creating Scanner object for user input

        System.out.print("Enter a number: ");
        int num = sc.nextInt(); // reading the number from user

        System.out.println("Multiplication Table of " + num + ":");

        // loop from 1 to 10 to calculate and print table
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }
}
/* output
Enter a number: 5
Multiplication Table of 5:
5 x 1 = 5
5 x 2 = 10
5 x 3 = 15
5 x 4 = 20
5 x 5 = 25
5 x 6 = 30
5 x 7 = 35
5 x 8 = 40
5 x 9 = 45
5 x 10 = 50
*/