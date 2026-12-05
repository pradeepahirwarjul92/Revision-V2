package com.heg.strings;

import java.util.Stack;

public class P018_RemoveAdjacentDuplicates {
	 public static String removeDuplicates(String s) {

	        Stack<Character> stack = new Stack<>();

	        for (int i = 0; i < s.length(); i++) {

	            char ch = s.charAt(i);

	            if (!stack.isEmpty() && stack.peek() == ch) {

	                stack.pop();

	            } else {

	                stack.push(ch);
	            }
	        }

	        StringBuilder result = new StringBuilder();

	        for (char ch : stack) {
	            result.append(ch);
	        }

	        return result.toString();
	    }

	    public static void main(String[] args) {

	        String s = "abbaca";

	        System.out.println(removeDuplicates(s));
	    }
}
