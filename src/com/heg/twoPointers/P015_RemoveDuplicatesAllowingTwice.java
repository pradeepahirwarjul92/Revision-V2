package com.heg.twoPointers;

import java.util.HashMap;
import java.util.Map;

public class P015_RemoveDuplicatesAllowingTwice {

	public static int removeDuplicates(int[] nums) {

	    Map<Integer, Integer> map = new HashMap<>();

	    int k = 0;

	    for (int i = 0; i < nums.length; i++) {

	        int count = map.getOrDefault(nums[i], 0);

	        if (count < 2) {

	            nums[k] = nums[i];
	            k++;

	            map.put(nums[i], count + 1);
	        }
	    }

	    return k;
	}
	
	
	public static int removeDuplicatesV1(int[] nums) {

		int n = nums.length;

		// First two elements are always allowed
		if (n <= 2) {
			return n;
		}

		int k = 2;

		for (int i = 2; i < n; i++) {

			// Allow at most two occurrences
			if (nums[i] != nums[k - 2]) {

				nums[k] = nums[i];

				k++;
			}
		}

		return k;
	}

	public static void main(String[] args) {

		int[] nums = { 1, 1, 1, 2, 2, 3};

		int k = removeDuplicates(nums);

		System.out.println("Number of valid elements: " + k);

		System.out.print("Modified array: ");

		for (int i = 0; i < k; i++) {
			System.out.print(nums[i] + " ");
		}
	}
}
