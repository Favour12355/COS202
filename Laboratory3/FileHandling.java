//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory3;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileHandling {
    public static void main(String[] args) {

        try {
            File file = new File("scores.txt");
            Scanner input = new Scanner(file);

            int sum = 0;
            int count = 0;
            int largest = Integer.MIN_VALUE;

            while (input.hasNextInt()) {
                int number = input.nextInt();

                sum += number;
                count++;

                if (number > largest) {
                    largest = number;
                }
            }

            input.close();

            if (count > 0) {
                System.out.println("Sum: " + sum);
                System.out.println("Largest: " + largest);
                System.out.println("Average: " + (double) sum / count);
            } else {
                System.out.println("No valid numbers found.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Sorry, scores.txt does not exist.");
        }
    }
}