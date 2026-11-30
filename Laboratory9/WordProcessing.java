//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory9;

import java.util.Scanner;

public class WordProcessing {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine().trim();

        if (sentence.isEmpty()) {

            System.out.println("Number of words: 0");
            System.out.println("No words entered.");

        } else {

            String[] words = sentence.split("\\s+");

            String longest = words[0];

            System.out.println("\nEach word:");

            for (int i = 0; i < words.length; i++) {

                System.out.println(words[i]);

                if (words[i].length() > longest.length()) {
                    longest = words[i];
                }
            }

            System.out.println("\nNumber of words: " + words.length);

            System.out.println("Longest word: " + longest);
        }

        input.close();
    }
}