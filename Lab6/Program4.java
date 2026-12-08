// 4. Write a Java program that accesses a character at a user-entered position in a string and handles StringIndexOutOfBoundsException.
import java.util.Scanner;

class Program4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // creating Scanner object for user input
        String text = "JavaProgramming";      // sample string of length 15

        System.out.println("String: " + text);
        System.out.print("Enter a character position (0 to " + (text.length() - 1) + "): ");
        int position = sc.nextInt(); // reading position from user

        try {
            // accessing character at the given position
            char ch = text.charAt(position);
            System.out.println("Character at position " + position + ": " + ch);
        } catch (StringIndexOutOfBoundsException e) {
            // handling invalid string index exception
            System.out.println("Error: Position " + position + " is out of bounds for string length " + text.length() + ".");
        }
    }
}
/* output
String: JavaProgramming
Enter a character position (0 to 14): 20
Error: Position 20 is out of bounds for string length 15.
*/