//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory7;

public class MathUtilTest {

    public static void main(String[] args) {

        System.out.println("TESTING PRIME NUMBERS");

        System.out.println(MathUtil.isPrime(2));
        System.out.println(MathUtil.isPrime(7));
        System.out.println(MathUtil.isPrime(10));
        System.out.println(MathUtil.isPrime(13));


        System.out.println("\nTESTING FACTORIAL");

        System.out.println(MathUtil.factorial(3));
        System.out.println(MathUtil.factorial(4));
        System.out.println(MathUtil.factorial(5));
        System.out.println(MathUtil.factorial(6));


        System.out.println("\nTESTING GCD");

        System.out.println(MathUtil.gcd(12, 8));
        System.out.println(MathUtil.gcd(20, 10));
        System.out.println(MathUtil.gcd(15, 5));
        System.out.println(MathUtil.gcd(24, 18));


        System.out.println("\nTESTING POWER");

        System.out.println(MathUtil.power(2, 3));
        System.out.println(MathUtil.power(3, 2));
        System.out.println(MathUtil.power(4, 2));
        System.out.println(MathUtil.power(5, 3));
    }
}