package com.heg.dp.two2Dp;

public class P011_UniquePaths {
	
	static int uniquePaths(int m , int n) {
		
		int[][] dp = new int[m][n];
		
		//First row : only one way
		
		for(int j =0; j < n ; j++) {
			dp[0][j] = 1;
		}
		
		//First column : only one way
		for(int i =0; i< m ; i++) {
			dp[i][0] = 1;
		}
		
		//Fill the remaining cells
		
		for(int i =1 ; i < m ; i ++) {
			
			for(int j = 1; j < n ; j ++) {
				
				dp[i][j] = dp[i - 1][j] 
						+ dp[i][j-1];
				
			}
		}
		
		return dp[m-1][n-1];
		
	}
	
	public static void main(String[] args) {
		int m = 3, n = 3;
		
		System.out.println(uniquePaths(m , n));
	}

}
