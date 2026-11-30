//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory9;

import java.util.Scanner;

public class EmailCheck {

    public static boolean isValidEmail(String email) {

        if (email.contains(" ")) {
            return false;
        }

        int atPosition = email.indexOf('@');

        if (atPosition <= 0) {
            return false;
        }

        if (atPosition != email.lastIndexOf('@')) {
            return false;
        }

        int dotPosition = email.indexOf('.', atPosition + 1);

        if (dotPosition <= atPosition + 1) {
            return false;
        }

        if (dotPosition == email.length() - 1) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your email address: ");

        String email = input.nextLine();

        if (isValidEmail(email)) {

            System.out.println("Valid email address.");

        } else {

            System.out.println("Invalid email address.");
        }

        input.close();
    }
}