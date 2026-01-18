/*
 * package practice.java;
 * 
 * public class PalindromeString {
 * 
 * public static void main(String[]args) {
 * 
 * String input = "Madam"; String reversed = "";
 * 
 * for (int i = input.length() -1;1>=0; i--) { reversed = reversed +
 * input.charAt(i); }
 * 
 * if (input.equals(reversed)) { System.out.println(input + " is a Palindrome");
 * } else { System.out.println(input + " is NOT a Palindrome"); } } }
 */

package practice.java;

public class PalindromeString {

    public static void main(String[] args) {

        String input = "IndianI";
        String reversed = "";

        for (int i = input.length() - 1; i >= 0; i--) {
            reversed = reversed + input.charAt(i);
        }

        if (input.equals(reversed)) {
            System.out.println(input + " is a Palindrome");
        } else {
            System.out.println(input + " is NOT a Palindrome");
        }
    }
}
