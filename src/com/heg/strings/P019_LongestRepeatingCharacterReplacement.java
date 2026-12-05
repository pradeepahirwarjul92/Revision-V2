package com.heg.strings;

public class P019_LongestRepeatingCharacterReplacement {
	public static int characterReplacement(String s, int k) {

        int[] freq = new int[26];

        int left = 0;
        int maxFreq = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            // Add current character
            freq[ch - 'A']++;

            // Update maximum frequency
            maxFreq = Math.max(
                maxFreq,
                freq[ch - 'A']
            );

            // Calculate replacements needed
            int windowLength = right - left + 1;

            int replacements = windowLength - maxFreq;

            // Shrink window if invalid
            if (replacements > k) {

                freq[s.charAt(left) - 'A']--;

                left++;
            }

            // Update maximum window length
            maxLength = Math.max(
                maxLength,
                right - left + 1
            );
        }

        return maxLength;
    }

    public static void main(String[] args) {

        String s = "AABABBA";
        int k = 1;

        System.out.println(
            characterReplacement(s, k)
        );
    }
}
