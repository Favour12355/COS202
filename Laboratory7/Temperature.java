//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory7;

public class Temperature {

    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static void main(String[] args) {

        System.out.println("Celsius\tFahrenheit");

        for (int c = 0; c <= 100; c += 10) {

            System.out.println(c + "\t" + celsiusToFahrenheit(c));
        }

        System.out.println("\n100 Fahrenheit in Celsius: "
                + fahrenheitToCelsius(100));
    }
}