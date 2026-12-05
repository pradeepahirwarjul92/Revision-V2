package com.heg.dp.knsapsackDP;

public class P001_0_1Knapsack {
	
	static int knapsack(int W, int [] val,int[] wt) {
		
		int n = wt.length;
		int[] dp = new int[W+1];
		
		for(int i =0; i< n; i++) {
			
			for(int w = W; w >= wt[i]; w--) {
				
				int pick = val[i] + dp[w - wt[i]];
				
				int notPick = dp[w];
				
				dp[w] = Math.max(pick, notPick);
				
			}
			
		}
		return dp[W];
		
	}
	
	public static void main(String[] args) {
		int W = 4;
		int[] val = {1, 2, 3};
		int[] wt  = {4, 3, 2};
		
		System.out.println(knapsack(W,val,wt));
	}

}
