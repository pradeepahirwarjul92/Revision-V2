package com.heg.stackD;

import java.util.Arrays;
import java.util.Stack;

public class P016_NextSmallerElement {

	 public static int[] nextSmallerElement(int[] arr) {

	        int n = arr.length;

	        int[] ans = new int[n];

	        Stack<Integer> stack = new Stack<>();

	        // Traverse from right to left
	        for (int i = n - 1; i >= 0; i--) {

	            // Remove greater or equal elements
	            while (!stack.isEmpty() &&
	                   stack.peek() >= arr[i]) {

	                stack.pop();
	            }

	            // Find next smaller element
	            if (stack.isEmpty()) {
	                ans[i] = -1;
	            } else {
	                ans[i] = stack.peek();
	            }

	            // Push current element
	            stack.push(arr[i]);
	        }

	        return ans;
	    }

	    public static void main(String[] args) {

	        int[] arr = {4, 8, 5, 2, 25};

	        int[] result = nextSmallerElement(arr);

	        System.out.println("Next Smaller Elements:");

	        System.out.println(Arrays.toString(result));
	    }
}
