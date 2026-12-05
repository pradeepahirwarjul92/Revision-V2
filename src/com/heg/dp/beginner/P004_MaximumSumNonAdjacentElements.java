package com.heg.dp.beginner;

public class P004_MaximumSumNonAdjacentElements {
	
	static int findMaxSum(int arr[]) {
		
		int n = arr.length;
		int[] dp = new int[n];
		dp[0] = arr[0];
		
		for(int i = 1 ; i < n ; i++) {
			
			//Pick current element
			
			int pick = arr[i];
			
			if(i > 1) {
				pick += dp[i - 2];
			}
			
			// Do not pick current element
			int notPick = dp[i - 1];
			
			//Store maximum sum 
			
			dp[i] = Math.max(pick, notPick);
			
		}
		
		return dp[n - 1];
		
	}
	
	public static void main(String[] args) {
		int[] arr = {2, 1, 4, 9};
		
		System.out.println(findMaxSum(arr));
		
	}

}
