// 5. Write a Java program with a method that accepts an integer array and returns the largest element.
import java.util.Scanner;

class Program5 {
    // method to find and return the largest element in an integer array
    static int findLargest(int arr[]) {
        int max = arr[0]; // assuming the first element is the largest

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; // updating max when a larger value is found
            }
        }
        return max;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // creating Scanner object for user input

        System.out.print("Enter the number of elements in the array: ");
        int size = sc.nextInt(); // reading array size

        int numbers[] = new int[size]; // declaring integer array

        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt(); // reading elements into the array
        }

        int largest = findLargest(numbers); // calling the method
        System.out.println("Largest element in the array: " + largest);
    }
}
/* output
Enter the number of elements in the array: 5
Enter 5 integers:
12 45 7 89 23
Largest element in the array: 89
*/