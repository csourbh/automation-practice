package practice.java;

public class PalindromeTwoPointer {

	public static void main(String[] args) {
		String input = "radar";
		boolean isPalindrome = true;
		int left =0;
		int right = input.length()-1;
		
		while ( left < right ) {
			if (input.charAt(left)!=input.charAt(right)) {
				isPalindrome= false;
				break;
			}
			left++;
			right--;
		}
		if (isPalindrome) {
			System.out.println(input + " is a Palindrome");
		}else {
			System.out.println(input + " is Not a Palindrome");
	
			
		}
		
	}
}
