package com.heg.recursion;

public class P011_CheckPalindromRecursively {
	
	public static int reverseNumber(int n , int rev) {
		
		//Base condition
		
		if( n ==0) {
			return rev;
		}
		
		//Extract Last digit
		int digit = n %10;
		
		//Build reversed number 
		rev = rev * 10 + digit;
		
		return reverseNumber(n/10, rev);
	}
	
	public static boolean isPalindrome(int n ) {
		int original = n;
		int reverse = reverseNumber(n,0);
		
		return original == reverse;
	}
	
	public static void main(String[] args) {
		
		int n = 121;
		
		if(isPalindrome(n)) {
			System.out.println(n + " is a Palindrome Number");
		}else {
			System.out.println(n + " is a Nit Palindrome Number");
		}
		
	}

}
