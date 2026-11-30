//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
public class DigitSum {
    public static void main(String[] args) {
        //three-digits integer
        int number = 472;
        //Extracting the hundeds digits
        int hundreds = number / 100;
        // Extracting the tens digits
        int tens = (number / 10 ) % 10;
        //Extracting the units digits
        int units = number % 10;
        //Adding the Digits
        int sum = hundreds + tens + units;
        //output
        System.out.println("Hundreds: " + hundreds);
        System.out.println("Tens: " + tens);
        System.out.println("Units: " + units);

        System.out.println("Sum of Digits: " + sum);
    }
}

