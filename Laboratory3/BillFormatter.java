//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory3;
import java.util.Scanner;

public class BillFormatter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total = 0;

        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter item name: ");
            String item = input.nextLine();

            System.out.print("Enter price: ");
            double price = input.nextDouble();

            System.out.print("Enter quantity: ");
            int quantity = input.nextInt();
            input.nextLine();

            double subtotal = price * quantity;
            total += subtotal;

            System.out.printf("%-15s %5d %10.2f%n",
                    item, quantity, subtotal);
        }

        System.out.printf("Total: %.2f%n", total);

        input.close();
    }
}