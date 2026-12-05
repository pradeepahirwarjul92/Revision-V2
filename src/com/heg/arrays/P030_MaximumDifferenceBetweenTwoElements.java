package com.heg.arrays;

public class P030_MaximumDifferenceBetweenTwoElements {
	public static int maxDifference(int[] arr) {

        if (arr == null || arr.length < 2) {
            return -1;
        }

        int minElement = arr[0];
        int maxDiff = arr[1] - arr[0];

        for (int i = 1; i < arr.length; i++) {

            // Calculate difference
            maxDiff = Math.max(maxDiff, arr[i] - minElement);

            // Update minimum element
            minElement = Math.min(minElement, arr[i]);
        }

        return maxDiff;
    }

    public static void main(String[] args) {

        int[] arr = {2, 3, 10, 6, 4, 8, 1};

        int result = maxDifference(arr);

        System.out.println("Maximum Difference: " + result);
    }
}
