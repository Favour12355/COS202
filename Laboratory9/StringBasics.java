//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory9;

import java.util.Scanner;

public class StringBasics {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        System.out.println("Length: " + sentence.length());

        if (sentence.length() > 0) {

            System.out.println("First character: " + sentence.charAt(0));

            System.out.println("Last character: "
                    + sentence.charAt(sentence.length() - 1));

        } else {

            System.out.println("The sentence is empty.");
        }

        System.out.println("Uppercase: " + sentence.toUpperCase());

        System.out.println("Lowercase: " + sentence.toLowerCase());

        input.close();
    }
}