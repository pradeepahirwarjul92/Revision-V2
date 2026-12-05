package com.heg.slidingWindow;

import java.util.HashSet;

public class P007_LongestSubstringWithoutRepeatingCharacter {

	public static String longestSubstring(String s) {

		HashSet<Character> set = new HashSet<>();

		int left = 0;
		int maxLength = 0;
		int startIndex = 0;

		for (int right = 0; right < s.length(); right++) {

			// Remove duplicate characters
			while (set.contains(s.charAt(right))) {
				set.remove(s.charAt(left));
				left++;
			}

			// Add current character
			set.add(s.charAt(right));

			// Update maximum length and starting index
			if (right - left + 1 > maxLength) {

				maxLength = right - left + 1;
				startIndex = left;
			}
		}

		// Return actual longest substring
		return s.substring(startIndex, startIndex + maxLength);
	}

	public static int lengthOfLongestSubstring(String s) {

		HashSet<Character> set = new HashSet<>();
		int left = 0;
		int maxLength = 0;

		for (int right = 0; right < s.length(); right++) {

			// Remove duplicate characters
			while (set.contains(s.charAt(right))) {
				set.remove(s.charAt(left));
				left++;
			}

			// Add current character
			set.add(s.charAt(right));

			// Calculate window length
			maxLength = Math.max(maxLength, right - left + 1);
		}
		return maxLength;
	}

	public static void main(String[] args) {

		String s = "abcabcbb";

		int result = lengthOfLongestSubstring(s);
	//	String strResult = longestSubstring(s);

	//	System.out.println("Input: " + s);
		System.out.println("Longest substring length: " + result);
	//	System.out.println("\nLongest substring length: " + strResult);
	}
}
