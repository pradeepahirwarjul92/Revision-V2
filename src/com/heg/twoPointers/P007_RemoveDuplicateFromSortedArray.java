package com.heg.twoPointers;

public class P007_RemoveDuplicateFromSortedArray {
	public static int removeDuplicates(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        int j = 0;

        for (int i = 1; i < nums.length; i++) {

            // Found a new unique element
            if (nums[i] != nums[j]) {

                j++;

                nums[j] = nums[i];
            }
        }

        return j + 1;
    }

    public static void main(String[] args) {

        int[] nums = {1, 1, 2, 2, 3};

        int k = removeDuplicates(nums);

        System.out.println("Unique count: " + k);

        System.out.print("Modified array: ");

        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
