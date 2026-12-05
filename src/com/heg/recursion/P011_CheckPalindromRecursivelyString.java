package com.heg.recursion;

public class P011_CheckPalindromRecursivelyString {

	public static boolean isPalindrome(
			String str, 
			int start, 
			int end) {
		
		//Base condition 
		if(start>= end) {
			return true;
		}
		
		
		//Compare first and last character
		
		if(str.charAt(start) != str.charAt(end)) {
			return false;
		}
		
		return isPalindrome(str, start +1, end-1);

	}

	public static void main(String[] args) {

		String str = "MADAM";

		if (isPalindrome(str, 0, str.length() - 1)) {
			System.out.println(str + " is a Palindrome String");
		} else {
			System.out.println(str + " is not a Palindrome String");
		}

	}

}
