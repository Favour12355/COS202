//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory5;

import java.util.Scanner;

public class FactorialPower {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number (0 to 20): ");
        int n = input.nextInt();

        if (n < 0 || n > 20) {
            System.out.println("Please enter a number between 0 and 20.");
        } else {

            long factorial = 1;
            long power = 1;

            // Calculate factorial
            for (int i = 1; i <= n; i++) {
                factorial *= i;
            }

            // Calculate 2 raised to power n
            for (int i = 1; i <= n; i++) {
                power *= 2;
            }

            System.out.println(n + "! = " + factorial);
            System.out.println("2^" + n + " = " + power);
        }
        
        input.close();
    }
}