package practice.java;

public class ReverseString {
	
	public static void main(String[] args) {
		//ReverseStringUsingArray without String builder
		
		String input = "Hello World";
		String reversed = "";
		//loop form last character to first character
		for (int i=input.length()-1; i>=0; i--) {
			reversed= reversed+input.charAt(i);}
		
			System.out.println("Original String: "+ input);
			System.out.println("Reversed String: " + reversed);
		}
		
		
		
		
}
