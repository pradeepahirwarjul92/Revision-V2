package com.heg.slidingWindow;

import java.util.Arrays;

public class P013_MinimumSizeSubarraySum {

	public static int minSubArrayLen(int target,int[] nums) {
		int left =0;
		int sum =0;
		int minLength = Integer.MAX_VALUE;
		
		for(int right = 0; right < nums.length ; right ++) {
			
			//Expand window
			sum +=nums[right];
			
			//Shrink window while sum >= target
			
			while(sum >= target) {
				int windowLength = right - left +1;
				
				//Update minimum lenght 
				minLength = Math.min(minLength, windowLength);
				
				
				//Remove left element
				sum -= nums[left];
				left++;
			}
			
		}
		return minLength == Integer.MAX_VALUE ? 0 : minLength;
	}
	
	
	 public static int[] minSubArrayV1(int target, int[] nums) {

	        int left = 0;
	        int sum = 0;

	        int minLength = Integer.MAX_VALUE;
	        int startIndex = 0;

	        for (int right = 0; right < nums.length; right++) {

	            // Expand window
	            sum += nums[right];

	            // Shrink window while sum >= target
	            while (sum >= target) {

	                int windowLength = right - left + 1;

	                // Update minimum length and starting index
	                if (windowLength < minLength) {

	                    minLength = windowLength;
	                    startIndex = left;
	                }

	                // Remove left element
	                sum -= nums[left];
	                left++;
	            }
	        }

	        // No valid subarray found
	        if (minLength == Integer.MAX_VALUE) {
	            return new int[0];
	        }

	        // Return actual minimum subarray
	        return Arrays.copyOfRange(
	                nums, startIndex, startIndex + minLength
	        );
	    }
	
	  public static void main(String[] args) {

	        int target = 7;

	        int[] nums = {2, 3, 1, 2, 4, 3};

	        int result = minSubArrayLen(target, nums);

	        System.out.println("Minimum subarray length: " + result);
	        
	        
	        int[] resultV1 = minSubArrayV1(target, nums);

	        System.out.println("Minimum Subarray: "
	                + Arrays.toString(resultV1));

	        System.out.println("Minimum Length: "
	                + resultV1.length);
	    }
}
