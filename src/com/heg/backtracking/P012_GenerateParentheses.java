package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P012_GenerateParentheses {

	public static List<String> generateParenthesis(int n){
		List<String> result = new ArrayList();
		
		backtrack("",n,0,0,result);
		return result;
	}
	
	static void backtrack(
			String current,
			int n , 
			int open,
			int close,			
			List<String> result) {
		
		//Base condition
		
		if(current.length() == 2 *n) {
			result.add(current);
			return;
		}
		
		//Choice 1: Add opeining bracket
		if(open<n) {
			backtrack(current + "(",n, open +1, close, result);
		}
		
		if(close<open) {
			backtrack(current +  ")",n, open, close +1, result);
		}
		
	}
	
	public static void main(String[] args) {
		int n = 3;
		System.out.println(generateParenthesis(n));
	}
}
