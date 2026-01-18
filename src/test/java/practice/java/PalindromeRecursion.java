package practice.java;

public class PalindromeRecursion {

	static boolean isPalindrome(String str,int start,int end) {
		if (start >= end)
			return true ;
			
		if (str.charAt(start) != str.charAt(end)) 
				return false ;
			return isPalindrome(str,start + 1, end -1);
		}
			
			public static void main(String[] args) {
					String input= "racecar";
					
				
					if (isPalindrome(input,0, input.length()-1)) {
						System.out.println(input + " Palindrome");
					} else {
						System.out.println(input +  " Not a Palindrome");
				
			
			
		}
		
		
	}
}
