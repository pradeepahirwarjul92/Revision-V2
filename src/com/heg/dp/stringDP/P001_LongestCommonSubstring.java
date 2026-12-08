package com.heg.dp.stringDP;

public class P001_LongestCommonSubstring {

	static int longestCommonSubstr(String s1, String s2) {

	        int m = s1.length();
	        int n = s2.length();

	        // dp[i][j] = length of common substring
	        // ending at s1[i-1] and s2[j-1]
	        int[][] dp = new int[m + 1][n + 1];

	        int maxLength = 0;

	        for (int i = 1; i <= m; i++) {

	            for (int j = 1; j <= n; j++) {

	                // If characters match
	                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {

	                    dp[i][j] = 1 + dp[i - 1][j - 1];

	                    maxLength = Math.max(maxLength, dp[i][j]);

	                } else {

	                    // Substring must be continuous
	                    dp[i][j] = 0;
	                }
	            }
	        }

	        return maxLength;
	    }
	
	public static void main(String[] args) {
		String s1 = "ABCDGH";
		String s2 = "ACDGHR";
		System.out.println(longestCommonSubstr(s1, s2));
	}
}
