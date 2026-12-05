package com.heg.stackD;

import java.util.Stack;

public class P005_LargestRectangleInHistogram {
	 public static long largestRectangleArea(int[] heights) {

	        Stack<Integer> stack = new Stack<>();

	        long maxArea = 0;

	        int n = heights.length;

	        // Traverse all bars + one extra iteration
	        for (int i = 0; i <= n; i++) {

	            int currentHeight = (i == n) ? 0 : heights[i];

	            // Pop while current height is smaller
	            while (!stack.isEmpty() &&
	                   heights[stack.peek()] > currentHeight) {

	                int poppedIndex = stack.pop();

	                int height = heights[poppedIndex];

	                int width;

	                if (stack.isEmpty()) {
	                    width = i;
	                } else {
	                    width = i - stack.peek() - 1;
	                }

	                long area = (long) height * width;

	                maxArea = Math.max(maxArea, area);
	            }

	            // Push current index
	            if (i < n) {
	                stack.push(i);
	            }
	        }

	        return maxArea;
	    }

	    public static void main(String[] args) {

	        int[] heights = {2, 1, 5, 6, 2, 3};

	        long result = largestRectangleArea(heights);

	        System.out.println("Largest Rectangle Area: " + result);
	    }
}
