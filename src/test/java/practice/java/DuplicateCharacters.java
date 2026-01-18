/*
 * package practice.java;
 * 
 * import java.util.Map;
 * 
 * public class DuplicateCharacters {
 * 
 * public static void main(String[]args) { String input = "Programing";
 * 
 * 
 * //Create HashMap to store Character and its count // HashMap<Character,
 * Integer> charCountMap = new HashMap<>(); // //Convert input String into char
 * array // char[] chars = input.toCharArray(); // count each character //
 * Create HashMap to store character count HashMap<Character, Integer>
 * charCountMap = new HashMap<>();
 * 
 * // Convert string to char array char[] chars = input.toCharArray();
 * 
 * for (char ch : chars) { if (charCountMap.containskey(ch)) {
 * charCountMap.put(ch,charCountMap.get(ch+1); }else { charCountMap.put(ch,1); }
 * } // Print Duplicate Characters
 * 
 * System.out.println("Duplicate Characters :" ); for
 * (Map.Entry<Character,Integer>entry : CharCountMap.entrySet())
 * if(entry.getValue()>1) { System.out.println(entry.getkey()+ " : " +
 * entry.getValue());
 * 
 * }
 * 
 * }
 * 
 * 
 * 
 * }
 * 
 * }
 */


package practice.java;

import java.util.HashMap;
import java.util.Map;

public class DuplicateCharacters {

    public static void main(String[] args) {

        String input = "automation";

        // Create HashMap to store character count
        HashMap<Character, Integer> charCountMap = new HashMap<>();

        // Convert string to char array
        char[] chars = input.toCharArray();

        // Count each character
        for (char ch : chars) {
            if (charCountMap.containsKey(ch)) {
                charCountMap.put(ch, charCountMap.get(ch) + 1);
            } else {
                charCountMap.put(ch, 1);
            }
        }

        // Print duplicate characters
        System.out.println("Duplicate characters:");
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
    }
}


