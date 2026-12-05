package com.heg.strings;

import java.util.HashMap;
import java.util.Map;

public class P011_MinimumWindowSubstring {
	  public static String minWindow(String s, String t) {

	        if (s.length() == 0 || t.length() == 0 ||
	            s.length() < t.length()) {
	            return "";
	        }

	        // Required character frequencies
	        Map<Character, Integer> need = new HashMap<>();

	        for (char ch : t.toCharArray()) {
	            need.put(ch, need.getOrDefault(ch, 0) + 1);
	        }

	        // Current window frequencies
	        Map<Character, Integer> window = new HashMap<>();

	        int required = need.size();
	        int formed = 0;

	        int left = 0;

	        int minLength = Integer.MAX_VALUE;
	        int startIndex = 0;

	        for (int right = 0; right < s.length(); right++) {

	            char ch = s.charAt(right);

	            // Expand window
	            window.put(ch, window.getOrDefault(ch, 0) + 1);

	            // Check whether this character's requirement is satisfied
	            if (need.containsKey(ch) &&
	                window.get(ch).intValue() == need.get(ch).intValue()) {

	                formed++;
	            }

	            // Shrink window while it is valid
	            while (formed == required) {

	                int windowLength = right - left + 1;

	                // Update minimum window
	                if (windowLength < minLength) {
	                    minLength = windowLength;
	                    startIndex = left;
	                }

	                char leftChar = s.charAt(left);

	                // Remove left character
	                if (need.containsKey(leftChar)) {

	                    if (window.get(leftChar).intValue()
	                        == need.get(leftChar).intValue()) {

	                        formed--;
	                    }
	                }

	                window.put(
	                    leftChar,
	                    window.get(leftChar) - 1
	                );

	                left++;
	            }
	        }

	        if (minLength == Integer.MAX_VALUE) {
	            return "";
	        }

	        return s.substring(startIndex, startIndex + minLength);
	    }

	    public static void main(String[] args) {

	        String s = "ADOBECODEBANC";
	        String t = "ABC";

	        System.out.println(minWindow(s, t));
	    }
}
