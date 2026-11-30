//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory7;

public class AreaOverload {

    // Area of a square
    public static double area(int side) {
        return side * side;
    }

    // Area of a rectangle
    public static double area(double length, double width) {
        return length * width;
    }

    // Area of a circle
    public static double area(double radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {

        System.out.println("Area of square: " + area(5));

        System.out.println("Area of rectangle: " + area(5.0, 4.0));

        System.out.println("Area of circle: " + area(3.5));
    }
}