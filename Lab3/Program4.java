// 4. Write a Java program to print numbers from 1 to 20, but use continue to skip all multiples of 3.
class Program4 {
    public static void main(String args[]) {
        System.out.println("Numbers from 1 to 20 (skipping multiples of 3):");

        // loop running from 1 to 20
        for (int i = 1; i <= 20; i++) {
            if (i % 3 == 0) { // checking if the number is a multiple of 3
                continue;     // skipping the current iteration
            }
            System.out.print(i + " ");
        }
    }
}
/* output
Numbers from 1 to 20 (skipping multiples of 3):
1 2 4 5 7 8 10 11 13 14 16 17 19 20
*/