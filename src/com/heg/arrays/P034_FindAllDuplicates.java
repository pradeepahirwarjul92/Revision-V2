package com.heg.arrays;

import java.util.ArrayList;
import java.util.List;

public class P034_FindAllDuplicates {
	public static List<Integer> findDuplicates(int[] nums) {

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {

            int index = Math.abs(nums[i]) - 1;

            // Already visited means duplicate
            if (nums[index] < 0) {
                result.add(index + 1);
            } else {
                // Mark as visited
                nums[index] = -nums[index];
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};

        List<Integer> result = findDuplicates(nums);

        System.out.println("Duplicates: " + result);
    }
}
