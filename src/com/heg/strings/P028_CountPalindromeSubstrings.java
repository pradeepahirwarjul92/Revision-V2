package com.heg.strings;

public class P028_CountPalindromeSubstrings {

	 public static int countSubstrings(String s) {

	        int count = 0;

	        for (int i = 0; i < s.length(); i++) {

	            // Odd-length palindromes
	            count += expandAroundCenter(s, i, i);

	            // Even-length palindromes
	            count += expandAroundCenter(s, i, i + 1);
	        }

	        return count;
	    }

	    public static int expandAroundCenter(
	            String s, int left, int right) {

	        int count = 0;

	        while (left >= 0 &&
	               right < s.length() &&
	               s.charAt(left) == s.charAt(right)) {

	            count++;

	            left--;
	            right++;
	        }

	        return count;
	    }

	    public static void main(String[] args) {

	        String s = "aaa";

	        System.out.println(countSubstrings(s));
	    }
}
