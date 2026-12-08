// 3. Write a Java program to swap the values of two integer variables without using a third variable.
class Program3 {
    public static void main(String args[]) {
        int a = 10;    // first integer variable
        int b = 20;    // second integer variable

        // displaying values before swapping
        System.out.println("Before Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // swapping logic without using a third variable
        a = a + b;
        b = a - b;
        a = a - b;

        // displaying values after swapping
        System.out.println("After Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
/* output
Before Swapping:
a = 10
b = 20
After Swapping:
a = 20
b = 10
*/