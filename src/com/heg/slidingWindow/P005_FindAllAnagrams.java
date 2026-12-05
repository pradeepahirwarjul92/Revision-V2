package com.heg.slidingWindow;

import java.util.ArrayList;
import java.util.List;

public class P005_FindAllAnagrams {

	public static List<Integer> findAnagrams(String s , String p){
		List<Integer> result = new ArrayList<>();
		
		if(s == null || p == null ||
				p.isEmpty() || s.length() < p.length()
				) {
			return result;
		}
		
		int freq[] = new int[128];
		
		//Step1 : store frequncy of characters in p
		for(char ch : p.toCharArray()) {
			freq[ch] ++;
		}
		
		int left = 0;
		int right = 0;
		int required = p.length();
		
		//Step 2 Sliding window
		
		while(right < s.length()) {
			char ch = s.charAt(right);
			
			//Add charcter to window
			
			if(freq[ch] > 0) {
				required --;
			}
			
			freq[ch]--;
			right++;
			
			//Step3 : Maintain fixed window size
			
			if(right - left > p.length()) {
				char leftCHar = s.charAt(left);
				freq[leftCHar]++;
				
				if(freq[leftCHar] > 0) {
					required++;
				}
				left++;
			}
			
			//Step4 : check for anagram
			if(required == 0 && right-left == p.length()) {
				result.add(left);
			}
		}
		return result;
		
	}
	
	  public static List<String> findAnagramsV1(String s, String p) {

	        List<String> result = new ArrayList<>();

	        if (s == null || p == null ||
	                p.isEmpty() || s.length() < p.length()) {

	            return result;
	        }

	        int freq[] = new int[128];

	        // Step 1: Store frequency of characters in p
	        for (char ch : p.toCharArray()) {
	            freq[ch]++;
	        }

	        int left = 0;
	        int right = 0;

	        int required = p.length();

	        // Step 2: Sliding Window
	        while (right < s.length()) {

	            char ch = s.charAt(right);

	            // Add character to window
	            if (freq[ch] > 0) {
	                required--;
	            }

	            freq[ch]--;
	            right++;

	            // Step 3: Maintain fixed window size
	            if (right - left > p.length()) {

	                char leftChar = s.charAt(left);

	                freq[leftChar]++;

	                if (freq[leftChar] > 0) {
	                    required++;
	                }

	                left++;
	            }

	            // Step 4: Check for anagram
	            if (required == 0 &&
	                    right - left == p.length()) {

	                result.add(s.substring(left, right));
	            }
	        }

	        return result;
	    }

	
	 public static void main(String[] args) {

	        String s = "cbaebabacd";
	        String p = "abc";

	        List<Integer> result = findAnagrams(s, p);

	        System.out.println(result);
	        
	        
	        List<String> resultList = findAnagramsV1(s, p);

	        System.out.println("Anagram Substrings: " + resultList);
	    }
}
