package com.heg.stackD;

import java.util.Stack;

public class P011_DecodeString {
	  public static String decodeString(String s) {

	        Stack<Integer> countStack = new Stack<>();
	        Stack<StringBuilder> stringStack = new Stack<>();

	        StringBuilder currentString = new StringBuilder();
	        int number = 0;

	        for (char ch : s.toCharArray()) {

	            if (Character.isDigit(ch)) {

	                number = number * 10 + (ch - '0');

	            } 
	            else if (ch == '[') {

	                countStack.push(number);
	                stringStack.push(currentString);

	                currentString = new StringBuilder();
	                number = 0;

	            } 
	            else if (ch == ']') {

	                int count = countStack.pop();

	                StringBuilder previousString = stringStack.pop();

	                for (int i = 0; i < count; i++) {
	                    previousString.append(currentString);
	                }

	                currentString = previousString;

	            } 
	            else {

	                currentString.append(ch);

	            }
	        }

	        return currentString.toString();
	    }

	    public static void main(String[] args) {

	        String s = "3[a2[c]]";

	        System.out.println("Input: " + s);

	        System.out.println("Output: " + decodeString(s));
	    }
}
