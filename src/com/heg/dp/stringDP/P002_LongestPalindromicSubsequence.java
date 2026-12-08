package com.heg.dp.stringDP;

public class P002_LongestPalindromicSubsequence {

	public static int longestPalindromeSubseq(String s) {

        int n = s.length();

        // Reverse the original string
        String rev = new StringBuilder(s).reverse().toString();

        // dp[i][j] = LCS length of first i and j characters
        int[][] dp = new int[n + 1][n + 1];

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n; j++) {

                // If characters match
                if (s.charAt(i - 1) == rev.charAt(j - 1)) {

                    dp[i][j] = 1 + dp[i - 1][j - 1];

                } else {

                    // If characters don't match
                    dp[i][j] = Math.max(
                        dp[i - 1][j],
                        dp[i][j - 1]
                    );
                }
            }
        }

        return dp[n][n];
    }
	
	public static void main(String[] args) {
		String s = "bbbab";
		
		System.out.println(longestPalindromeSubseq(s));
		
	}
}
