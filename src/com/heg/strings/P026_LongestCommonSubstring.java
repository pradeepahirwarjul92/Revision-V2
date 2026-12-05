package com.heg.strings;

public class P026_LongestCommonSubstring {
	 public static int longestCommonSubstring(String s1, String s2) {

	        int n = s1.length();
	        int m = s2.length();

	        int[][] dp = new int[n + 1][m + 1];

	        int maxLength = 0;

	        for (int i = 1; i <= n; i++) {

	            for (int j = 1; j <= m; j++) {

	                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {

	                    dp[i][j] = dp[i - 1][j - 1] + 1;

	                    maxLength = Math.max(maxLength, dp[i][j]);

	                } else {

	                    dp[i][j] = 0;
	                }
	            }
	        }

	        return maxLength;
	    }

	    public static void main(String[] args) {

	        String s1 = "abcde";
	        String s2 = "abfce";

	        System.out.println(longestCommonSubstring(s1, s2));
	    }
}
