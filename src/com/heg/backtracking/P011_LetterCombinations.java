package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P011_LetterCombinations {
	 static String[] keypad = {
		        "", "", "abc", "def",
		        "ghi", "jkl", "mno",
		        "pqrs", "tuv", "wxyz"
		    };
	 
	public static List<String> letterCombinations(String digits){
		List<String> result = new ArrayList();
		
		if(digits == null || digits.isEmpty()) {
			return result;
		}
		
		backtrack(new StringBuilder(),digits,0,result);
		return result;
	}
	
	static void backtrack(
			StringBuilder current,
			String digits,
			int index,			
			List<String>result) {
		
		//Base condition
		if(index == digits.length()) {
			result.add(current.toString());
			return;
		}
		
		
		//Get Letters for current digit
		String letters = keypad[digits.charAt(index) - '0'];
		
		//Try every letter
		
		for(int i =0; i< letters.length() ; i++) {
			
			//Choose 
			current.append(letters.charAt(i));
			
			//Explore
			backtrack(current,digits, index+1,  result);
			
			//Unchoose
			current.deleteCharAt(current.length() - 1);
			
		}
		
	}
	
	public static void main(String[] args) {
		String digits = "23";
		System.out.println(letterCombinations(digits));
	} 
	

}
