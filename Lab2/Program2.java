// 2. Write a Java program to print all even numbers between 1 and 100 using a while loop.
class Program2 {
    public static void main(String args[]) {
        int i = 1; // initializing loop counter

        System.out.println("Even numbers between 1 and 100:");

        // while loop running from 1 to 100
        while (i <= 100) {
            if (i % 2 == 0) { // checking if the number is divisible by 2
                System.out.print(i + " ");
            }
            i++; // incrementing counter
        }
    }
}
/* output
Even numbers between 1 and 100:
2 4 6 8 10 12 14 16 18 20 ... 96 98 100
*/