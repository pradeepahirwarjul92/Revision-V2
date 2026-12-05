package com.heg.twoPointers;

import java.util.Arrays;

public class P001_TwoSumSortedArray {
	
	  public static int[] twoSum(int[] numbers, int target) {

	        int left = 0;
	        int right = numbers.length - 1;

	        while (left < right) {

	            int sum = numbers[left] + numbers[right];

	            if (sum == target) {

	                // Return 1-based indices
	                return new int[]{left + 1, right + 1};

	            } else if (sum < target) {

	                // Need a larger sum
	                left++;

	            } else {

	                // Need a smaller sum
	                right--;
	            }
	        }

	        // No solution found
	        return new int[]{-1, -1};
	    }

	    public static void main(String[] args) {

	        int[] numbers = {2, 7, 11, 15};
	        int target = 9;

	        int[] result = twoSum(numbers, target);

	        System.out.println(Arrays.toString(result));
	    }

}
