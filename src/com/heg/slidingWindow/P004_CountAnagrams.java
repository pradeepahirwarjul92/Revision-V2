package com.heg.slidingWindow;

import java.util.ArrayList;
import java.util.List;

public class P004_CountAnagrams {

	public static int countAnagrams(String s, String p) {
		int n = s.length();
		int k = p.length();

		if (k == 0 || k > n) {
			return 0;
		}

		// Frequncy array
		int[] freq = new int[26];

		// count charactes in pattern p

		for (int i = 0; i < k; i++) {
			freq[p.charAt(i) - 'a']++;
		}

		int left = 0;
		int count = 0;

		// Sliding window

		for (int right = 0; right < n; right++) {
			// add current character

			freq[s.charAt(right) - 'a']--;

			// shrinl window if size exceeds k
			if (right - left + 1 > k) {

				freq[s.charAt(left) - 'a']++;
				left++;

			}

			// check when window size is exactly k

			if (right - left + 1 == k) {

				boolean isAnagram = true;

				for (int i = 0; i < 26; i++) {

					if (freq[i] != 0) {
						isAnagram = false;
						break;
					}

				}
				if (isAnagram) {
					count++;
				}
			}
		}
		return count;
	}

	
	  public static List<String> countAnagramsV1(String s, String p) {

	        List<String> result = new ArrayList<>();

	        int n = s.length();
	        int k = p.length();

	        if (k == 0 || k > n) {
	            return result;
	        }

	        // Frequency array
	        int[] freq = new int[26];

	        // Count characters in pattern p
	        for (int i = 0; i < k; i++) {
	            freq[p.charAt(i) - 'a']++;
	        }

	        int left = 0;

	        // Sliding window
	        for (int right = 0; right < n; right++) {

	            // Add current character
	            freq[s.charAt(right) - 'a']--;

	            // Shrink window if size exceeds k
	            if (right - left + 1 > k) {

	                freq[s.charAt(left) - 'a']++;

	                left++;
	            }

	            // Check when window size is exactly k
	            if (right - left + 1 == k) {

	                boolean isAnagram = true;

	                for (int i = 0; i < 26; i++) {

	                    if (freq[i] != 0) {
	                        isAnagram = false;
	                        break;
	                    }
	                }

	                if (isAnagram) {

	                    // Store actual anagram substring
	                    result.add(s.substring(left, right + 1));
	                }
	            }
	        }

	        return result;
	    }
	  
	  
	public static void main(String[] args) {

		String s = "forxxorfxdofr";
		String p = "for";

		int result = countAnagrams(s, p);

		System.out.println("Total anagrams: " + result);
		
		
		  List<String> resultV1 = countAnagramsV1(s, p);

	        System.out.println("Anagram Substrings: " + resultV1);

	        System.out.println("Total Anagrams: " + resultV1.size());
	}
}
