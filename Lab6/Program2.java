// 2. Write a Java program that accepts an array index from the user and handles ArrayIndexOutOfBoundsException.
import java.util.Scanner;

class Program2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);  // creating Scanner object for user input
        int numbers[] = {10, 20, 30, 40, 50}; // array of size 5 (valid indices: 0 to 4)

        System.out.print("Enter an array index (0 to 4): ");
        int index = sc.nextInt(); // reading index from user

        try {
            // accessing element at user-entered index
            System.out.println("Element at index " + index + ": " + numbers[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            // handling invalid array index exception
            System.out.println("Error: Index " + index + " is out of bounds for array length " + numbers.length + ".");
        }
    }
}
/* output
Enter an array index (0 to 4): 7
Error: Index 7 is out of bounds for array length 5.
*/