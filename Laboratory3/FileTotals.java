//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory3;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileTotals {
    public static void main(String[] args) {
        int sum = 0;
        int largest = Integer.MIN_VALUE;
        int count = 0;
        File file = new File("scores.txt");
        try {
            Scanner input = new Scanner(file);
            while (input.hasNextInt()) {
                int number = input.nextInt();

                sum += number;
                count++;

                if (number > largest) {
                    largest = number;
                }
            }

            input.close();

            System.out.println("Sum: " + sum);
            System.out.println("Largest: " + largest);

            if (count > 0) {
                System.out.println("Average: " + (double) sum / count);
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}