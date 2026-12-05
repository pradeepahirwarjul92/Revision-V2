package com.heg.slidingWindow;

import java.util.Arrays;

public class P001_MaximumSumSubarraySizeK {
	
	

	public static int maxSumSubarray(int[] arr, int k) {

		int windowSum = 0;
		int maxSum = Integer.MIN_VALUE;

		// Calculate first window sum

		for (int i = 0; i < k; i++) {
			windowSum += arr[i];
		}

		maxSum = windowSum;

		// Slide the window

		for (int i = k; i < arr.length; i++) {

			windowSum = windowSum + arr[i] - arr[i - k];
			maxSum = Math.max(maxSum, windowSum);
		}
		return maxSum;

	}
	
	public static int[] maxSumSubarrayV1(int[] arr, int k) {

        int windowSum = 0;
        int maxSum = Integer.MIN_VALUE;

        int startIndex = 0;

        // Calculate first window sum
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        maxSum = windowSum;

        // Slide the window
        for (int i = k; i < arr.length; i++) {

            windowSum = windowSum + arr[i] - arr[i - k];

            if (windowSum > maxSum) {

                maxSum = windowSum;

                // Store starting index
                startIndex = i - k + 1;
            }
        }

        // Return actual subarray
        return Arrays.copyOfRange(
                arr, startIndex, startIndex + k
        );
    }

	
	
	public static int maxSum(int[] arr, int k) {
		int left =0;
		int sum = 0;
		int max = 0;
		
		for(int right =0; right < arr.length ; right++) {
			sum = sum + arr[right];
			
			//Maintaining window size k 
			
			if(right-left +1 == k) {
				
				max = Math.max(max, sum);
				
				//remove left element
				sum = sum - arr[left];
				left++;
				
			}
			
		}
		return max;
	}
	
	public static void main(String[] args) {

		int[] arr = { 2, 1, 5, 1, 3, 2 };
		int k = 3;

		int result = maxSum(arr, k);
		
		int[] resultArr = maxSumSubarrayV1(arr, k);

		System.out.println("Maximum Subarray Sum: " + result);
		System.out.println(Arrays.toString(resultArr));
	}
}
