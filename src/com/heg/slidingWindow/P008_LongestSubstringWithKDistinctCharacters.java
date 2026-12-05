package com.heg.slidingWindow;

import java.util.HashMap;
import java.util.Map;

public class P008_LongestSubstringWithKDistinctCharacters {
	
	public static int longestSubstring(String s, int k) {
		if(s == null || s.length() == 0 || k <= 0) {
			return 0;
		}
		
		Map<Character,Integer> map = new HashMap();
		
		int left = 0;
		int maxLenght = 0;
		
		for(int right = 0 ; right < s.length() ; right ++) {
			
			//Add current character
			char ch = s.charAt(right);
			map.put(ch, map.getOrDefault(ch, 0)+1);
			
			//shrink window if distinct character exceed k
			while(map.size() > k) {
				char leftChar = s.charAt(left);
				map.put(leftChar, map.get(leftChar) -1);
				
				if(map.get(leftChar) == 0) {
					map.remove(leftChar);
				}
				left++;
			}
			//Update answer when exactly k distinct characters 
			if(map.size() == k) {
				int windowLength = right - left +1;
				maxLenght = Math.max(maxLenght, windowLength);
			}
		}
		return maxLenght;
	}
	
	 public static String longestSubstringV1(String s, int k) {

	        if (s == null || s.length() == 0 || k <= 0) {
	            return "";
	        }

	        Map<Character, Integer> map = new HashMap<>();

	        int left = 0;
	        int maxLength = 0;
	        int startIndex = 0;

	        for (int right = 0; right < s.length(); right++) {

	            // Add current character
	            char ch = s.charAt(right);

	            map.put(ch, map.getOrDefault(ch, 0) + 1);

	            // Shrink window if distinct characters exceed k
	            while (map.size() > k) {

	                char leftChar = s.charAt(left);

	                map.put(leftChar, map.get(leftChar) - 1);

	                if (map.get(leftChar) == 0) {
	                    map.remove(leftChar);
	                }

	                left++;
	            }

	            // Update answer when exactly k distinct characters
	            if (map.size() == k) {

	                int windowLength = right - left + 1;

	                if (windowLength > maxLength) {

	                    maxLength = windowLength;

	                    // Store starting index
	                    startIndex = left;
	                }
	            }
	        }

	        // Return actual longest substring
	        return s.substring(startIndex, startIndex + maxLength);
	    }
	
    public static void main(String[] args) {

        String s = "aabacbebebe";
        int k = 3;

        int result = longestSubstring(s, k);

        System.out.println("Longest substring length: " + result);
        
        
        String resultV1 = longestSubstringV1(s, k);

        System.out.println("Longest substring: " + resultV1);
        System.out.println("Length: " + resultV1.length());
    }
}
