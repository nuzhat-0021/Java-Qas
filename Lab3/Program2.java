// 2. Write a Java program to accept marks and display the grade using an if-else-if ladder.
import java.util.Scanner;

class Program2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // creating Scanner object for user input

        System.out.print("Enter marks (0 to 100): ");
        int marks = sc.nextInt(); // reading marks from user

        // determining grade using if-else-if ladder
        if (marks >= 90 && marks <= 100) {
            System.out.println("Grade: A+");
        } else if (marks >= 80 && marks < 90) {
            System.out.println("Grade: A");
        } else if (marks >= 70 && marks < 80) {
            System.out.println("Grade: B");
        } else if (marks >= 60 && marks < 70) {
            System.out.println("Grade: C");
        } else if (marks >= 50 && marks < 60) {
            System.out.println("Grade: D");
        } else if (marks >= 0 && marks < 50) {
            System.out.println("Grade: F (Fail)");
        } else {
            System.out.println("Invalid marks entered.");
        }
    }
}
/* output
Enter marks (0 to 100): 85
Grade: A
*/