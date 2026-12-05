package com.heg.strings;

import java.util.Arrays;

public class P020_PermutationInString {
	public static boolean checkInclusion(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if (n > m) {
            return false;
        }

        int[] s1Count = new int[26];
        int[] windowCount = new int[26];

        // Count characters in s1 and first window
        for (int i = 0; i < n; i++) {

            s1Count[s1.charAt(i) - 'a']++;

            windowCount[s2.charAt(i) - 'a']++;
        }

        // Check first window
        if (Arrays.equals(s1Count, windowCount)) {
            return true;
        }

        // Slide the window
        for (int i = n; i < m; i++) {

            // Add new character
            windowCount[s2.charAt(i) - 'a']++;

            // Remove character leaving the window
            windowCount[s2.charAt(i - n) - 'a']--;

            if (Arrays.equals(s1Count, windowCount)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        String s1 = "ab";
        String s2 = "eidbaooo";

        System.out.println(checkInclusion(s1, s2));
    }
}
