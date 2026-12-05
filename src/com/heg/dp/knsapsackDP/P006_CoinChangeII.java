package com.heg.dp.knsapsackDP;

public class P006_CoinChangeII {

	public static int change(int amount, int[] coins) {

		// dp[a] = number of combinations to make amount a
		int[] dp = new int[amount + 1];

		// One way to make amount 0: choose no coins
		dp[0] = 1;

		// Process each coin
		for (int coin : coins) {

			// Forward traversal because coins can be reused
			for (int a = coin; a <= amount; a++) {

				dp[a] += dp[a - coin];
			}
		}

		return dp[amount];
	}

	public static void main(String[] args) {
		int[] coins = { 1, 2, 5 };
		int amount = 5;

		System.out.println(change(amount, coins));

	}

}
