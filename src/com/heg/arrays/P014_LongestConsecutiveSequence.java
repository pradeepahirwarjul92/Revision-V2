package com.heg.arrays;

import java.util.HashSet;
import java.util.Set;

public class P014_LongestConsecutiveSequence {
	public static int longestConsecutive(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        Set<Integer> set = new HashSet<>();

        // Store all elements
        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        // Check every number
        for (int num : set) {

            // Start only from the beginning of a sequence
            if (num == Integer.MIN_VALUE || !set.contains(num - 1)) {

                int currentNum = num;
                int count = 1;

                // Find consecutive numbers
                while (currentNum != Integer.MAX_VALUE &&
                       set.contains(currentNum + 1)) {

                    currentNum++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }

    public static void main(String[] args) {

        int[] nums = {100, 4, 200, 1, 3, 2};

        int result = longestConsecutive(nums);

        System.out.println("Longest Consecutive Sequence: " + result);
    }
}
