/*Adejumo Adebisi
CIS/CSC/24/020
COMPUTER SCIENCE
 */
public class Circle {
    public static void main(String[] args) {
        double radius = 7.5;
        double area = Math.PI * Math.pow(radius, 2);
        double circumference = 2 * Math.PI * radius;
        System.out.println("Radius: " + radius);
        System.out.printf("Area: %.2f%n", area );
        System.out.printf("Circumference: %2f%n", circumference);
    }
}
