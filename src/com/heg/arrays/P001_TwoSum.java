package com.heg.arrays;

import java.util.Arrays;
import java.util.HashMap;

public class P001_TwoSum {

	 public static int[] twoSum(int[] nums, int target) {

	        HashMap<Integer, Integer> map = new HashMap<>();

	        for (int i = 0; i < nums.length; i++) {

	            int complement = target - nums[i];

	            // Check whether complement exists
	            if (map.containsKey(complement)) {

	                return new int[] {
	                    map.get(complement), i
	                };
	            }

	            // Store number and its index
	            map.put(nums[i], i);
	        }

	        return new int[] {-1, -1};
	    }

	    public static void main(String[] args) {

	        int[] nums = {2, 7, 11, 15};
	        int target = 9;

	        int[] result = twoSum(nums, target);

	        System.out.println(Arrays.toString(result));
	    }
}
