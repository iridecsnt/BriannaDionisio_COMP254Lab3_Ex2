import java.util.Scanner;

public class BriannaDionisio_COMP254Lab3_Ex2 {

    // checks if string s is a palindrome recursively
    public static boolean isPalindrome(String s) {
        // base case: 0 or 1 characters left means it's a palindrome
        if (s.length() <= 1) {
            return true;
        }
        
        // check if the first and last letters match
        if (s.charAt(0) != s.charAt(s.length() - 1)) {
            return false;
        }
        
        // check the middle part by chopping off the ends
        return isPalindrome(s.substring(1, s.length() - 1));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a word to check: ");
        String word = input.nextLine();
        
        if (isPalindrome(word)) {
            System.out.println("Yes, it is a palindrome!");
        } else {
            System.out.println("No, not a palindrome.");
        }
        
        input.close();
    }
}