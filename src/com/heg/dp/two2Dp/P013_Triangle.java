package com.heg.dp.two2Dp;

import java.util.Arrays;
import java.util.List;

public class P013_Triangle {
	
	static int minimumTotal(List<List<Integer>> triangle) {

		int n = triangle.size();

		// Copy the last row into dp
		int[] dp = new int[n];

		for (int j = 0; j < n; j++) {
			dp[j] = triangle.get(n - 1).get(j);
		}

		// Start from the second-last row
		for (int i = n - 2; i >= 0; i--) {

			for (int j = 0; j <= i; j++) {

				int down = dp[j];
				int diagonal = dp[j + 1];

				dp[j] = triangle.get(i).get(j) + Math.min(down, diagonal);

			}
		}
		return dp[0];

	}
	
	public static void main(String[] args) {		
		List<List<Integer>> list = Arrays.asList(
			    Arrays.asList(2),
			    Arrays.asList(3, 4),
			    Arrays.asList(6, 5, 7),
			    Arrays.asList(4, 1, 8, 3)
			);
		
		System.out.println(minimumTotal(list));
	}

}
