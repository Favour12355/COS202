//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory3;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReportFile {
    public static void main(String[] args) {
        Scanner input =  new 
        Scanner(System.in);

        try {
            PrintWriter file = new PrintWriter("names.txt");

            for (int i = 1; i <= 5; i++) {
                System.out.print("Enter name: ");
                String name = input.nextLine();

                file.println(i + "." + name);
        }
         file.close();
                System.out.println("Name saved successfully.");
            } catch (FileNotFoundException e) {
                System.out.println("File error.");
            }
            input.close();
    }
}