//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory9;

import java.util.Scanner;

public class LetterFrequency {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] frequency = new int[26];

        System.out.println("Enter a paragraph:");

        String paragraph = input.nextLine();

        for (int i = 0; i < paragraph.length(); i++) {

            char ch = Character.toLowerCase(paragraph.charAt(i));

            if (ch >= 'a' && ch <= 'z') {

                frequency[ch - 'a']++;
            }
        }

        System.out.println("\nLETTER FREQUENCY TABLE");

        for (int i = 0; i < 26; i++) {

            char letter = (char) ('a' + i);

            System.out.println(letter + " : " + frequency[i]);
        }

        input.close();
    }
}