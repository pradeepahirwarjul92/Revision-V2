package com.heg.slidingWindow;

public class P014_MinimumWindowSubstring {

	public static String minWindow(String s, String t) {

		if (s == null || t == null || s.length() < t.length() || t.isEmpty()) {
			return "";
		}

		int[] freq = new int[128];

		// Step 1 : Store frequency of characters int t
		for (char ch : t.toCharArray()) {			
			freq[ch]++;
		}

		int left = 0;
		int right = 0;
		int required = t.length();

		int minLength = Integer.MAX_VALUE;
		int startIndex = 0;

		// Step 2: Sliding window

		while (right < s.length()) {

			char ch = s.charAt(right);

			// Include current character
			if (freq[ch] > 0) {
				required--;
			}

			freq[ch]--;
			right++;

			// Step 3: Shrink window when valid
			while (required == 0) {

				// Update minimum window
				if (right - left < minLength) {
					minLength = right - left;
					startIndex = left;
				}

				char leftChar = s.charAt(left);
				freq[leftChar]++;

				// Window is no longer valid
				if (freq[leftChar] > 0) {
					required++;
				}
				left++;
			}
		}
		// Step 4: Return result
		if (minLength == Integer.MAX_VALUE) {
			return "";
		}

		return s.substring(startIndex, startIndex + minLength);

	}

	public static void main(String[] args) {

		String s = "ADOBECODEBANC";
		String t = "ABC";
		String result = minWindow(s, t);	
		System.out.println("Minimum Window: " + result);
	}

}
