// 2. Write a Java program with a method that accepts a number and returns whether it is even or odd.
import java.util.Scanner;

class Program2 {
    // method to check if a number is even or odd and return the result
    static String checkEvenOdd(int num) {
        if (num % 2 == 0) {
            return "Even";
        } else {
            return "Odd";
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // creating Scanner object for user input

        System.out.print("Enter a number: ");
        int number = sc.nextInt(); // reading number from user

        String result = checkEvenOdd(number); // calling the method
        System.out.println(number + " is " + result + ".");
    }
}
/* output
Enter a number: 14
14 is Even.
*/