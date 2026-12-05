package com.heg.slidingWindow;

public class P017_PermutationInString {
	
	public static boolean checkInclusion(String s1,String  s2) {
		int n = s1.length();
		int m = s2.length();
		
		if(n > m) {
			return false;
		}
		
		//Frequency array for lowercase english letters
		 int[] freq = new int[26];
		 
		 //Count characters in s1
		 for(int i = 0 ; i<n ; i++) {
			 freq[s1.charAt(i) - 'a']++;
		 }
		 
		 int left = 0;
		 
		 //sliding window 
		 for(int right = 0 ; right < m ; right ++) {
			 
			 //add the current character
			 freq[s2.charAt(right) - 'a'] --;
			 
			 //If window size exceeds n , remove left character
			 if(right - left + 1 > n ) {
				 freq[s2.charAt(left) - 'a']++;
				 left++;
			 }
			 
			 //Check window when its size is exactly n 
			 
			 if(right - left + 1 == n) {
				 boolean match = true;
				 
				 for(int i = 0; i < 26 ; i++) {
					 if(freq[i] != 0) {
						 match = false;
						 break;
					 }
				 }
				 
				 if(match) {
					 return true;
				 }
			 }
		 }
		 return false;
	}
	
	
	public static String checkInclusionV1(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if (n > m) {
            return "";
        }

        // Frequency array for lowercase English letters
        int[] freq = new int[26];

        // Count characters in s1
        for (int i = 0; i < n; i++) {
            freq[s1.charAt(i) - 'a']++;
        }

        int left = 0;

        // Sliding window
        for (int right = 0; right < m; right++) {

            // Add current character
            freq[s2.charAt(right) - 'a']--;

            // Maintain fixed window size
            if (right - left + 1 > n) {

                freq[s2.charAt(left) - 'a']++;
                left++;
            }

            // Check window when size is exactly n
            if (right - left + 1 == n) {

                boolean match = true;

                for (int i = 0; i < 26; i++) {

                    if (freq[i] != 0) {
                        match = false;
                        break;
                    }
                }

                if (match) {
                    return s2.substring(left, right + 1);
                }
            }
        }

        return "";
    }

	public static void main(String[] args) {

        String s1 = "ab";
        String s2 = "eidbaooo";

        boolean result = checkInclusion(s1, s2);

        System.out.println("Does s2 contain a permutation of s1? " + result);
        
        
        String resultV1 = checkInclusionV1(s1, s2);

        if (!resultV1.isEmpty()) {
            System.out.println("Permutation found: " + resultV1);
        } else {
            System.out.println("Permutation not found");
        }
    }
}
