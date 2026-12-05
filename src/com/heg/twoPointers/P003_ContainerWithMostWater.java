package com.heg.twoPointers;

public class P003_ContainerWithMostWater {
	 public static int maxArea(int[] height) {

	        int left = 0;
	        int right = height.length - 1;

	        int maxArea = 0;

	        while (left < right) {

	            // Calculate current area
	            int width = right - left;

	            int minHeight = Math.min(
	                height[left],
	                height[right]
	            );

	            int area = minHeight * width;

	            // Update maximum area
	            maxArea = Math.max(maxArea, area);

	            // Move the shorter line
	            if (height[left] < height[right]) {
	                left++;
	            } else {
	                right--;
	            }
	        }

	        return maxArea;
	    }

	    public static void main(String[] args) {

	        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};

	        System.out.println("Maximum Water Area: " +
	                           maxArea(height));
	    }
}
