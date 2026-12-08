// 4. Write a Java program with an overloaded method named area() to calculate the area of a circle, rectangle, and square.
class Program4 {
    // overloaded method to calculate area of a circle (one double parameter)
    static double area(double radius) {
        return 3.14 * radius * radius;
    }

    // overloaded method to calculate area of a rectangle (two double parameters)
    static double area(double length, double breadth) {
        return length * breadth;
    }

    // overloaded method to calculate area of a square (one int parameter)
    static int area(int side) {
        return side * side;
    }

    public static void main(String args[]) {
        double circleRadius = 5.0;
        double rectLength = 6.0;
        double rectBreadth = 4.0;
        int squareSide = 4;

        // calling the overloaded area() methods
        System.out.println("Area of Circle: " + area(circleRadius));
        System.out.println("Area of Rectangle: " + area(rectLength, rectBreadth));
        System.out.println("Area of Square: " + area(squareSide));
    }
}
/* output
Area of Circle: 78.5
Area of Rectangle: 24.0
Area of Square: 16
*/