package com.heg.dp.beginner;

public class P005_HouseRobber {
	
	static int rob(int[] nums) {
		
		int n = nums.length;
		
		if(n == 1) {
			return nums[0];
		}
		
		int[] dp = new int[n];
		
		//Base cases 
		dp[0] = nums[0];
		dp[1] = Math.max(nums[0], nums[1]);
		
		//Dp calculation
		for(int i =2; i<n; i++) {
			
			//ROb current house
			int pick = nums[i] + dp[i - 2];
			
			//Skip curent house
			int notPick = dp[i-1];
			
			dp[i] = Math.max(pick, notPick);
			
		}
		return dp[n - 1];
		
	}
	
	public static void main(String[] args) {
	int[]	nums = {2, 7, 9, 3, 1};
	
	System.out.println(rob(nums));
	}

}
