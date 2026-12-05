package com.heg.slidingWindow;

public class P010_LongestRepeatingCharacterReplcement {

	public static int characterReplacement(String s, int k ) {
		int[] freq = new int[26];
		
		int left = 0;
		int maxFreq = 0;
		int maxLength = 0;
		
		for(int right = 0; right < s.length() ; right++) {
			
			//Add current character
			char ch = s.charAt(right);
			freq[ch - 'A'] ++;
			
			//update maximum frequncy 
			maxFreq = Math.max(maxFreq, freq[ch-'A']);
			
			//Shrink window if replacement excedd k
			
			while( (right - left +1) - maxFreq > k) {
				freq[s.charAt(left) - 'A']--;
				left++;
			}
			
			//Update maximum window length
			maxLength = Math.max(maxLength, right - left +1);
			
		}
		return maxLength;
	}
	
	
	  public static String characterReplacementV1(String s, int k) {

	        int[] freq = new int[26];

	        int left = 0;
	        int maxFreq = 0;
	        int maxLength = 0;
	        int startIndex = 0;

	        for (int right = 0; right < s.length(); right++) {

	            // Add current character
	            char ch = s.charAt(right);

	            freq[ch - 'A']++;

	            // Update maximum frequency
	            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

	            // Shrink window if replacements exceed k
	            while ((right - left + 1) - maxFreq > k) {

	                freq[s.charAt(left) - 'A']--;

	                left++;
	            }

	            // Calculate current window length
	            int windowLength = right - left + 1;

	            // Update maximum window
	            if (windowLength > maxLength) {

	                maxLength = windowLength;

	                // Store starting index
	                startIndex = left;
	            }
	        }

	        // Return actual longest substring
	        return s.substring(startIndex, startIndex + maxLength);
	    }

	public static void main(String[] args) {

        String s = "AABABBA";
        int k = 1;

        int result = characterReplacement(s, k);

        System.out.println("Longest repeating character length: " + result);
        
        
        String resultV1 = characterReplacementV1(s, k);

        System.out.println("Longest substring: " + resultV1);
        System.out.println("Length: " + resultV1.length());
    }
}
