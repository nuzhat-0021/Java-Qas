// 3. Write a Java program that converts a user-entered string into an integer and handles NumberFormatException.
import java.util.Scanner;

class Program3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // creating Scanner object for user input

        System.out.print("Enter a string to convert to an integer: ");
        String input = sc.nextLine(); // reading string from user

        try {
            // converting string into integer using Integer.parseInt()
            int number = Integer.parseInt(input);
            System.out.println("Converted Integer: " + number);
        } catch (NumberFormatException e) {
            // handling invalid number format exception
            System.out.println("Error: \"" + input + "\" is not a valid integer.");
        }
    }
}
/* output
Enter a string to convert to an integer: abc123
Error: "abc123" is not a valid integer.
*/