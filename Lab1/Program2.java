// 2. Write a Java program to swap the values of two variables using a third variable.
class Program2 {
    public static void main(String args[]) {
        int a = 10;    // first integer variable
        int b = 20;    // second integer variable
        int temp;      // temporary third variable for swapping

        // displaying values before swapping
        System.out.println("Before Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // swapping logic using third variable
        temp = a;
        a = b;
        b = temp;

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