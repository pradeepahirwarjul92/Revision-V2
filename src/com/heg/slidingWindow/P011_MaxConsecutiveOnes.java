package com.heg.slidingWindow;

import java.util.Arrays;

public class P011_MaxConsecutiveOnes {

	public static int findMaxConsecutiveOnes(int[] nums) {
		int count = 0;
		int maxCount = 0;
		
		for(int i =0 ; i <  nums.length ;i++) {
			if(nums[i] ==1) {
				count++;
				maxCount =Math.max(maxCount, count);
			}else {
				count =0;
			}
		}
		return maxCount;
	}
	
	public static int[] findMaxConsecutiveOnesArray(int[] nums) {

	    int count = 0;
	    int maxCount = 0;

	    int startIndex = 0;
	    int bestStartIndex = 0;

	    for (int i = 0; i < nums.length; i++) {

	        if (nums[i] == 1) {

	            if (count == 0) {
	                startIndex = i;
	            }

	            count++;

	            if (count > maxCount) {
	                maxCount = count;
	                bestStartIndex = startIndex;
	            }

	        } else {
	            count = 0;
	        }
	    }

	    return java.util.Arrays.copyOfRange(
	        nums, bestStartIndex, bestStartIndex + maxCount
	    );
	}
	
	   public static void main(String[] args) {

	        int[] nums = {1, 1, 0, 1, 1, 1};

	        int result = findMaxConsecutiveOnes(nums);

	        System.out.println("Maximum consecutive ones: " + result);
	        
	        int[] resultV1 = findMaxConsecutiveOnesArray(nums);

	        System.out.println("Maximum consecutive ones: " + Arrays.toString(resultV1));
	        
	    }
}
