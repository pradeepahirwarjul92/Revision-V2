package com.heg.arrays;

public class P021_MaximumProductSubarray {
	public static int maxProduct(int[] nums) {

        int maxProduct = nums[0];
        int minProduct = nums[0];

        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int num = nums[i];

            // Swap max and min if current number is negative
            if (num < 0) {
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }

            // Update maximum and minimum products
            maxProduct = Math.max(num, maxProduct * num);

            minProduct = Math.min(num, minProduct * num);

            // Update final answer
            result = Math.max(result, maxProduct);
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {2, 3, -2, 4};

        int result = maxProduct(nums);

        System.out.println("Maximum Product: " + result);
    }
}
