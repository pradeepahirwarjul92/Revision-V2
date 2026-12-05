package com.heg.recursion;

public class P003_ReverseString {
	
	public static String reverseString(String str) {
		
		if(str.isEmpty()) {
			return str;
		}
		
		return reverseString(str.substring(1)) +str.charAt(0);
	}
	
	public static void main(String[] args) {
		String str ="HELLO";
		
		System.out.println("Orignal string :: " +str);
		
		System.out.println("Reverse String :: " +reverseString(str));
	}

}
