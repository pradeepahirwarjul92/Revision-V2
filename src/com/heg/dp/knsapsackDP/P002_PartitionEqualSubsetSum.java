package com.heg.dp.knsapsackDP;

public class P002_PartitionEqualSubsetSum {
	
	static boolean canPartition(int[] nums) {
		int totalSum = 0;
		
		//Calculate total sum
		for(int num : nums) {
			totalSum +=num;
		}
		
		//Odd sum cannot be divided equally
		if(totalSum %2 != 0) {
			return false;
		}
		
		int target = totalSum /2;
		
		//dp[t] tells whether sum t is possible
 		boolean[] dp = new boolean[target+1];
 		
 		//sum 0 is always possible 
 		dp[0] = true;
 		
 		for(int num : nums) {
 			
 			//Traverse backward (0/1 knapsack)
 			
 			for(int t = target; t >= num ; t--) {
 				dp[t] = dp[t] || dp[t - num];
 			}
 			
 		}
 		
 		return dp[target];
		
	}
	
	public static void main(String[] args) {
		int[] nums = {1, 5, 11, 5};
		System.out.println(canPartition(nums));
	}

}
