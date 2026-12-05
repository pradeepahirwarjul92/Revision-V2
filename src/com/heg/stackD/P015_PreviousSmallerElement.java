package com.heg.stackD;

import java.util.Arrays;
import java.util.Stack;

public class P015_PreviousSmallerElement {
	public static int[] previousSmallerElement(int[] arr) {

		int n = arr.length;

		int[] ans = new int[n];

		Stack<Integer> stack = new Stack<>();

		// Traverse from left to right
		for (int i = 0; i < n; i++) {

			// Remove greater or equal elements
			while (!stack.isEmpty() && stack.peek() >= arr[i]) {

				stack.pop();
			}

			// Find previous smaller element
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

		int[] arr = { 4, 5, 2, 10, 8 };

		int[] result = previousSmallerElement(arr);

		System.out.println("Previous Smaller Elements:");

		System.out.println(Arrays.toString(result));
	}
}
