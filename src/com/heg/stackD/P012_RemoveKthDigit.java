package com.heg.stackD;

import java.util.Stack;

public class P012_RemoveKthDigit {
	public static String removeKdigits(String num, int k) {

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < num.length(); i++) {

            char digit = num.charAt(i);

            // Remove larger digits
            while (!stack.isEmpty() &&
                   k > 0 &&
                   stack.peek() > digit) {

                stack.pop();
                k--;
            }

            // Push current digit
            stack.push(digit);
        }

        // Remove remaining digits from the end
        while (k > 0 && !stack.isEmpty()) {
            stack.pop();
            k--;
        }

        // Build result
        StringBuilder result = new StringBuilder();

        for (char ch : stack) {
            result.append(ch);
        }

        // Remove leading zeros
        int i = 0;

        while (i < result.length() && result.charAt(i) == '0') {
            i++;
        }

        String ans = result.substring(i);

        // If empty, return 0
        return ans.isEmpty() ? "0" : ans;
    }

    public static void main(String[] args) {

        String num = "1432219";
        int k = 3;

        String result = removeKdigits(num, k);

        System.out.println("Smallest Number: " + result);
    }
}
