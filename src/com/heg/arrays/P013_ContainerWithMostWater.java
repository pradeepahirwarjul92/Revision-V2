package com.heg.arrays;

public class P013_ContainerWithMostWater {
	public static int maxArea(int[] height) {

        int left = 0;
        int right = height.length - 1;

        int maxWater = 0;

        while (left < right) {

            // Calculate width
            int width = right - left;

            // Find minimum height
            int minHeight = Math.min(
                height[left],
                height[right]
            );

            // Calculate current area
            int area = width * minHeight;

            // Update maximum area
            maxWater = Math.max(maxWater, area);

            // Move the smaller height pointer
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }

    public static void main(String[] args) {

        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};

        int result = maxArea(height);

        System.out.println("Maximum Water: " + result);
    }
}
