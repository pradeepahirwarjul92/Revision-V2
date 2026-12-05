package com.heg.dp.knsapsackDP;

public class P003_TargetSum {

	static int findTargetSumWays(int[] nums,int target) {
		int totalSum = 0;
		
		for(int num : nums) {
			totalSum += num;
		}
		
		//Target cannot be greter than the total Sum
		if(Math.abs(target) > totalSum) {
			return 0;
		}
		
		//Subset target must be a whole number
		if( (totalSum + target) % 2 != 0) {
			return 0;
		}
		
		int subsetTarget = (totalSum + target) /2;
		
		//dp[t] = number of ways to from sum t
		int[] dp = new int[subsetTarget + 1];
		
		//One way to make sum 0 : choose nothing
		dp[0] = 1 ;
		
		for(int num : nums) {
			for(int t = subsetTarget; t >= num; t--) {
				dp[t] += dp[t - num];
			}
		}
		return dp[subsetTarget];
	}
	public static void main(String[] args) {
		int[] nums = { 1, 1, 1, 1, 1 };
		int target = 3;
		
		System.out.println(findTargetSumWays(nums,target));
	}

}
