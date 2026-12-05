package com.heg.arrays;

public class P019_FindPeekElements {
	 public static int findPeakElement(int[] nums) {

	        int low = 0;
	        int high = nums.length - 1;

	        while (low < high) {

	            int mid = low + (high - low) / 2;

	            if (nums[mid] > nums[mid + 1]) {

	                // Peak lies at mid or on the left
	                high = mid;

	            } else {

	                // Peak lies on the right
	                low = mid + 1;
	            }
	        }

	        return low;
	    }

	    public static void main(String[] args) {

	        int[] nums = {1, 2, 3, 1};

	        int index = findPeakElement(nums);

	        System.out.println("Peak Index: " + index);
	        System.out.println("Peak Element: " + nums[index]);
	    }
}
