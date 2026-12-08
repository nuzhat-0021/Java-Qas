// 5. Write a Java program that demonstrates a NullPointerException and handles it using try-catch.
class Program5 {
    public static void main(String args[]) {
        String str = null; // initializing String reference to null

        try {
            // attempting to invoke length() on a null reference
            System.out.println("Length of string: " + str.length());
        } catch (NullPointerException e) {
            // handling NullPointerException
            System.out.println("Error: Cannot call methods on a null object.");
        }

        System.out.println("Program continues after handling NullPointerException.");
    }
}
/* output
Error: Cannot call methods on a null object.
Program continues after handling NullPointerException.
*/