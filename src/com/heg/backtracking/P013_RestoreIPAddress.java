package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P013_RestoreIPAddress {
	
	public static List<String> restoreIpAddress(String s){
		List<String> result = new ArrayList();
		
		if(s.length()<4 || s.length()>12) {
			return result;
		}
		
		backtrack(new ArrayList(),s, 0,  result);
		
		return result;
	}
	
	static void backtrack(
			List<String> current,
			String s, 
			int index, 			
			List<String>  result) {
		
		//Base condition 
		if(current.size() == 4) {
			if(index == s.length()) {
				result.add(String.join(".", current));
			}
			
			return;
		}
		
		//Try segmet lenght 1,2 and 3
		
		for(int len =1; len <=3 ; len++) {
			
			//check enough characters are avaialble
			
			if(index + len > s.length()) {
				break;
			}
			
			//Get current segment
			String segment = s.substring(index, index+len);
			
			//Validate segment
			if(!isValid(segment)){
				continue;
			}
			
			//1. Choose
			current.add(segment);
			
			//2. Explore
			backtrack(current,s, index + len,  result);
			
			//3. backtrack
			current.remove(current.size() - 1);
			
		}
		
	}
	
	static boolean isValid(String segment) {
		
		//Leading zero is not allowed
		
		if(segment.length() > 1 && segment.charAt(0) == '0') {
			return false;
		}
		
		int num = Integer.parseInt(segment);
		
		return num >=0 && num <= 255;
		
	}
	
	public static void main(String[] args) {
		String s = "25525511135";
		System.out.println(restoreIpAddress(s));
	}

}
