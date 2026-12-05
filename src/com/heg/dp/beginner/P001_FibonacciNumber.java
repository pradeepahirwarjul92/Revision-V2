package com.heg.dp.beginner;


public class P001_FibonacciNumber {

	static int fibV1(int n) {
		if (n <= 1) {
			return n;
		}

		int[] dp = new int[n + 1];

		dp[0] = 0;
		dp[1] = 1;

		// DP calculation
		for (int i = 2; i <= n; i++) {

			dp[i] = dp[i - 1] + dp[i - 2];

		}
		
		
		  // Print entire Fibonacci series
        for (int i = 0; i <= n; i++) {
            System.out.println(dp[i] + " ");
        }
        System.out.println();

		return dp[n];
	}

	public static void main(String[] args) {
		int n = 5;
		System.out.println("============================");
		System.out.println(fibV1(n));
		System.out.println("============================");
		

	}

}
