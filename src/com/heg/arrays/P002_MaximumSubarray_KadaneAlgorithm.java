package com.heg.arrays;

public class P002_MaximumSubarray_KadaneAlgorithm {
	public static int maxSubArray(int[] arr) {

        int currentSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            // Extend the previous subarray or start a new one
            currentSum = Math.max(arr[i], currentSum + arr[i]);

            // Update maximum sum
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        System.out.println(
            "Maximum Subarray Sum: " + maxSubArray(arr)
        );
    }
}
