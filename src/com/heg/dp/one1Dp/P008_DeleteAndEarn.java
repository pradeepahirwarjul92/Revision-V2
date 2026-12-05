package com.heg.dp.one1Dp;

public class P008_DeleteAndEarn {

	static int deleteAndEarn(int[] nums) {

		int max = 0;

		// Find maximum number

		for (int num : nums) {
			max = Math.max(max, num);
		}

		// Calculate ttal points

		int[] points = new int[max + 1];

		for (int num : nums) {
			points[num] += num;
		}

		// House Robber DP

		int[] dp = new int[max + 1];

		dp[0] = points[0];

		if (max >= 1) {
			dp[1] = Math.max(points[0], points[1]);
		}

		for (int i = 2; i <= max; i++) {

			int pick = points[i] + dp[i - 2];

			int notPick = dp[i - 1];

			dp[i] = Math.max(pick, notPick);

		}

		return dp[max];

	}

	public static void main(String[] args) {
		
		int[] nums = { 2, 2, 3, 3, 3, 4 };

		System.out.println(deleteAndEarn(nums));
	}

}
