// 1. Write a Java program that demonstrates an ArithmeticException by dividing a number by zero, and handle it using try-catch.
class Program1 {
    public static void main(String args[]) {
        int a = 20;   // dividend
        int b = 0;    // divisor set to zero

        try {
            // attempting division by zero
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            // handling division by zero exception
            System.out.println("Error: Cannot divide a number by zero.");
        }

        System.out.println("Program continues normally.");
    }
}
/* output
Error: Cannot divide a number by zero.
Program continues normally.
*/