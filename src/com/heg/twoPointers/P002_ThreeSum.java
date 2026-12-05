package com.heg.twoPointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P002_ThreeSum {
	 public static List<List<Integer>> threeSum(int[] nums) {

	        List<List<Integer>> result = new ArrayList<>();

	        Arrays.sort(nums);

	        int n = nums.length;

	        for (int i = 0; i < n - 2; i++) {

	            // Skip duplicate first elements
	            if (i > 0 && nums[i] == nums[i - 1]) {
	                continue;
	            }

	            // No possible triplet can sum to zero
	            // if the smallest remaining value is positive.
	            if (nums[i] > 0) {
	                break;
	            }

	            int left = i + 1;
	            int right = n - 1;

	            while (left < right) {

	                int sum = nums[i] + nums[left] + nums[right];

	                if (sum == 0) {

	                    result.add(Arrays.asList(
	                        nums[i],
	                        nums[left],
	                        nums[right]
	                    ));

	                    left++;
	                    right--;

	                    // Skip duplicate left values
	                    while (left < right &&
	                           nums[left] == nums[left - 1]) {
	                        left++;
	                    }

	                    // Skip duplicate right values
	                    while (left < right &&
	                           nums[right] == nums[right + 1]) {
	                        right--;
	                    }

	                } else if (sum < 0) {

	                    left++;

	                } else {

	                    right--;
	                }
	            }
	        }

	        return result;
	    }

	    public static void main(String[] args) {

	        int[] nums = {-1, 0, 1, 2, -1, -4};

	        System.out.println(threeSum(nums));
	    }
}
