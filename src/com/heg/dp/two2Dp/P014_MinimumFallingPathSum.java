package com.heg.dp.two2Dp;

public class P014_MinimumFallingPathSum {

	static int minFallingPathSum(int[][] matrix) {
		int n = matrix.length;
		int[][] dp = new int[n][n];
		
		//Base case : copy the first row
		for(int j =0; j < n ; j++) {
			dp[0][j] = matrix[0][j];
		}
		
		//Start from the second row 
		
		for(int i =1; i < n ; i ++) {
			
			for(int j =0; j<n ; j++) {
				
				int up = dp[i -1][j];
				
				int leftDiagonal = Integer.MAX_VALUE;
				int rightDiagonal = Integer.MAX_VALUE;
				
				//Top -left
				if(j > 0) {
					leftDiagonal = dp[i -1][j - 1];
				}
				
				//Top - right
				if(j < n -1) {
					rightDiagonal = dp[i - 1][j +1];
				}
				
				dp[i][j] = matrix[i][j]
						+Math.min(up, Math.min(leftDiagonal, rightDiagonal));
			}
			
		}
		
		//Find minimum value in last row
		int ans = Integer.MAX_VALUE;
		
		for(int j =0; j<n ; j ++) {
			ans = Math.min(ans, dp[n-1][j]);
		}
		
		return ans;
		
	}
	
	public static void main(String[] args) {
		int[][] matrix = { 
				{ 2, 1, 3 }, 
				{ 6, 5, 4 }, 
				{ 7, 8, 9 } 
				};
		
		System.out.println(minFallingPathSum(matrix));
	}

}
