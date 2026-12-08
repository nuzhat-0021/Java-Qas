// 5. Write a Java program that accepts the length and breadth of a rectangle from the user and calculates its area and perimeter.
import java.util.Scanner;

class Program5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);  // creating Scanner object for user input

        System.out.print("Enter length of rectangle: ");
        double length = sc.nextDouble();      // reading length

        System.out.print("Enter breadth of rectangle: ");
        double breadth = sc.nextDouble();     // reading breadth

        // calculating area and perimeter
        double area = length * breadth;
        double perimeter = 2 * (length + breadth);

        // displaying the results
        System.out.println("Area of Rectangle: " + area);
        System.out.println("Perimeter of Rectangle: " + perimeter);
    }
}
/* output
Enter length of rectangle: 5
Enter breadth of rectangle: 3
Area of Rectangle: 15.0
Perimeter of Rectangle: 16.0
*/