package com.heg.strings;

import java.util.HashMap;
import java.util.Map;

public class P024_FirstRepeatingCharacter {
	 public static Character firstRepeating(String s) {

	        Map<Character, Integer> map = new HashMap<>();

	        // Count frequency
	        for (int i = 0; i < s.length(); i++) {

	            char ch = s.charAt(i);

	            map.put(ch, map.getOrDefault(ch, 0) + 1);
	        }

	        // Find first character with frequency > 1
	        for (int i = 0; i < s.length(); i++) {

	            char ch = s.charAt(i);

	            if (map.get(ch) > 1) {
	                return ch;
	            }
	        }

	        return null;
	    }

	    public static void main(String[] args) {

	        String s = "abccba";

	        Character result = firstRepeating(s);

	        System.out.println(
	            result != null ? result : "No repeating character"
	        );
	    }
}
