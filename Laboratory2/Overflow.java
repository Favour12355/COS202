//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
public class Overflow {
    public static void main(String[] args) {
        int result = Integer.MAX_VALUE + 1;
        System.out.println("Integer result: " + result);
        long longResult = (long) Integer.MAX_VALUE + 1;
        System.out.println("Long result: " + longResult); 
    }
}
