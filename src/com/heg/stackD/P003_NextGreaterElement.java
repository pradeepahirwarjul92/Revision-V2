package com.heg.stackD;

import java.util.Arrays;
import java.util.Stack;

public class P003_NextGreaterElement {
	  public static int[] nextGreaterElement(int[] arr) {

	        int n = arr.length;

	        int[] ans = new int[n];

	        Stack<Integer> stack = new Stack<>();

	        for (int i = n - 1; i >= 0; i--) {

	            // Remove smaller or equal elements
	            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
	                stack.pop();
	            }

	            // If stack is empty, no greater element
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

	        int[] arr = {4, 5, 2, 10, 8};

	        int[] result = nextGreaterElement(arr);

	        System.out.println("Next Greater Elements:");

	        System.out.println(Arrays.toString(result));
	    }
}
