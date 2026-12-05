package com.heg.dp.knsapsackDP;

public class P004_SubsetSum {

	static Boolean isSubsetSum(int arr[], int sum) {
		boolean[] dp = new boolean[sum +1];
		
		//Sum 0 is alwasy possible using an empty subset
		dp[0] = true;
		
		
		for(int num : arr) {
			//Traverse backward to use each element only once
			for(int t = sum ; t >= num ; t--) {
				dp[t] = dp[t] || dp[t - num];
			}
		}
		return dp[sum];
	}
	public static void main(String[] args) {
		int[] arr = { 3, 34, 4, 12, 5, 2 };
		int   sum = 9;
		
		System.out.println(isSubsetSum(arr, sum));
		
	}
}
