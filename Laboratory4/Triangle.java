//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first side: ");
        int a = input.nextInt();

        System.out.print("Enter second side: ");
        int b = input.nextInt();

        System.out.print("Enter third side: ");
        int c = input.nextInt();

        if (a <= 0 || b <= 0 || c <= 0 ||
            a >= b + c || b >= a + c || c >= a + b) {

            System.out.println("These sides do not form a triangle");

        } else if (a == b && b == c) {
            System.out.println("Equilateral triangle");

        } else if (a == b || a == c || b == c) {
            System.out.println("Isosceles triangle");

        } else {
            System.out.println("Scalene triangle");
        }

        input.close();
    }
}