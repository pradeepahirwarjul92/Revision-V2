package com.heg.dp.one1Dp;

public class P007_HouseRobberII {

	static int rob(int[] nums) {

		int n = nums.length;

		// Only one house
		if (n == 1) {
			return nums[0];
		}

		// Case 1 : Exclude Last house
		int case1 = solve(nums, 0, n - 2);

		// Case 2 : Exclude first house
		int case2 = solve(nums, 1, n - 1);

		return Math.max(case1, case2);

	}

	// House Robber I logic

	public static int solve(int[] nums, int start, int end) {

		int n = end - start + 1;
		
		int[] dp = new int[n];
		
		dp[0] = nums[start];
		
		if(n == 1) {
			return dp[0];
		}
		
		dp[1] = Math.max(nums[start], nums[start + 1]);
		
		for(int i = 2; i < n ; i++) {
			
			int pick = nums[start + i] + dp[i - 2];
			
			int notPick = dp[i -1];
			
			dp[i] = Math.max(pick, notPick);
			
		}
		
		return dp[n - 1];
	}

	public static void main(String[] args) {
		int[] nums = { 2, 3, 2, 5, 1 };

		System.out.println(rob(nums));

	}

}
