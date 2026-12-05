package com.heg.arrays;

public class P035_MaximumCircularSubarraySum {
	public static int circularSubarraySum(int[] arr) {

        int totalSum = 0;

        int currMax = 0;
        int maxSum = Integer.MIN_VALUE;

        int currMin = 0;
        int minSum = Integer.MAX_VALUE;

        for (int num : arr) {

            // Maximum subarray sum (Kadane's)
            currMax = Math.max(num, currMax + num);
            maxSum = Math.max(maxSum, currMax);

            // Minimum subarray sum
            currMin = Math.min(num, currMin + num);
            minSum = Math.min(minSum, currMin);

            // Total array sum
            totalSum += num;
        }

        // If all elements are negative
        if (maxSum < 0) {
            return maxSum;
        }

        // Maximum circular subarray sum
        return Math.max(maxSum, totalSum - minSum);
    }

    public static void main(String[] args) {

        int[] arr = {8, -8, 9, -9, 10, -11, 12};

        System.out.println(
            "Maximum Circular Subarray Sum: "
            + circularSubarraySum(arr)
        );
    }
}
