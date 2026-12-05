package com.heg.arrays;

public class P022_SubarrayWithGivenSum {
	 public static int[] subarraySum(int[] arr, int target) {

	        int left = 0;
	        int sum = 0;

	        for (int right = 0; right < arr.length; right++) {

	            sum += arr[right];

	            // Shrink window if sum exceeds target
	            while (sum > target && left <= right) {
	                sum -= arr[left];
	                left++;
	            }

	            // Check target sum
	            if (sum == target && left <= right) {
	                return new int[]{left + 1, right + 1};
	            }
	        }

	        return new int[]{-1};
	    }

	    public static void main(String[] args) {

	        int[] arr = {1, 2, 3, 7, 5};

	        int target = 12;

	        int[] result = subarraySum(arr, target);

	        if (result.length == 1 && result[0] == -1) {
	            System.out.println("Subarray not found");
	        } else {
	            System.out.println("Start Index: " + result[0]);
	            System.out.println("End Index: " + result[1]);
	        }
	    }
}
