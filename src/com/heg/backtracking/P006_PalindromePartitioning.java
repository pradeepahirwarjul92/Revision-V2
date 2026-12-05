package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P006_PalindromePartitioning {
	
	public static void findPartitions(
			List<String> current, 
			String str, 
			int start
			) {
		
		//Base condition
		if(start == str.length()) {
			System.out.println(current);
			return;
		}
		
		
		//Try every possible substring
		
		for(int end = start ; end < str.length() ; end++) {
			
			String substring = str.substring(start, end +1);
			
			//check palindrome
			
			if(!isPalindrome(substring)) {
				continue;
			}
			
			//chosse 
			current.add(substring);
			
			//Recursive call 
			findPartitions(current, str, end+1);
			
			//Backtrack
			current.remove(current.size() - 1);
			
		}
	}
	
	
	public static boolean isPalindrome(String str) {
		int left = 0;
		int right = str.length() - 1;
		
		while(left < right) {
			if(str.charAt(left) != str.charAt(right)) {
				return false;
			}
			left++;
			right --;
		}
		return true;
	}
	
	public static void main(String[] args) {
		String str = "aab";
		findPartitions(
				new ArrayList(), 
				str, 
				0);
	}

}
