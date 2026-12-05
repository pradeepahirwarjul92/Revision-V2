package com.heg.strings;

public class P004_CheckAnagram {
	public static boolean isAnagram(String s1, String s2) {

        if (s1.length() != s2.length()) {
            return false;
        }

        int[] freq = new int[26];

        // Increase frequency
        for (int i = 0; i < s1.length(); i++) {

            freq[s1.charAt(i) - 'a']++;
        }

        // Decrease frequency
        for (int i = 0; i < s2.length(); i++) {

            freq[s2.charAt(i) - 'a']--;
        }

        // Check all frequencies
        for (int count : freq) {

            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        System.out.println(isAnagram("listen", "silent"));
    }
}
