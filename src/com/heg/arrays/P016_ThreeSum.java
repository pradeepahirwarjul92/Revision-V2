package com.heg.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P016_ThreeSum {
	 public static List<List<Integer>> threeSum(int[] nums) {

	        List<List<Integer>> result = new ArrayList<>();

	        int n = nums.length;

	        Arrays.sort(nums);

	        for (int i = 0; i < n - 2; i++) {

	            // Skip duplicate first elements
	            if (i > 0 && nums[i] == nums[i - 1]) {
	                continue;
	            }

	            int left = i + 1;
	            int right = n - 1;

	            while (left < right) {

	                long sum = (long) nums[i] + nums[left] + nums[right];

	                if (sum == 0) {

	                    result.add(Arrays.asList(
	                        nums[i],
	                        nums[left],
	                        nums[right]
	                    ));

	                    left++;
	                    right--;

	                    // Skip duplicate left elements
	                    while (left < right &&
	                           nums[left] == nums[left - 1]) {
	                        left++;
	                    }

	                    // Skip duplicate right elements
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

	        List<List<Integer>> result = threeSum(nums);

	        System.out.println("Unique Triplets:");

	        for (List<Integer> triplet : result) {
	            System.out.println(triplet);
	        }
	    }
}
