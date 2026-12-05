package com.heg.slidingWindow;

public class P015_BinarySubarrayWithSum {

	public static int numSubarraysWithSum(int[] nums, int goal) {
		
		return atMostSum(nums,goal) - atMostSum(nums, goal - 1);
	}
	
	public static int  atMostSum(int[] nums, int goal) {
		
		if(goal < 0) {
			return 0;
		}
		
		int left = 0;
		int sum = 0;
		int count = 0;
		
		for(int right =0; right < nums.length ; right ++) {
			//Expand window
			sum += nums[right];
			
			//shrink window if sum exceeds goal 
			
			while(sum > goal) {
				sum -=nums[left];
				left++;
			}
			
			//count all valid subarray ending at right
			count += right - left +1;
		}
		return count;
	}
	
    public static void main(String[] args) {

        int[] nums = {1, 0, 1, 0, 1};

        int goal = 2;

        int result = numSubarraysWithSum(nums, goal);

        System.out.println("Number of subarrays: " + result);
    }
}
