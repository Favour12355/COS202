//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory9;

public class StringPalindrome {

    public static boolean isPalindrome(String text) {

        String cleaned = text.toLowerCase()
                .replaceAll("[^a-z0-9]", "");

        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {

            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        String text = "A man, a plan, a canal: Panama";

        System.out.println("Sentence: " + text);

        if (isPalindrome(text)) {

            System.out.println("It is a palindrome.");

        } else {

            System.out.println("It is not a palindrome.");
        }
    }
}