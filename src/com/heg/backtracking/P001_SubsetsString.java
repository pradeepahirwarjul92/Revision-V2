package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P001_SubsetsString {
	
	public static void findSubsetsString(List<String> current , String str, int index ) {
		
		if(str.length() == index) {
			System.out.println(current);
			return;
		}
		
		current.add(String.valueOf(str.charAt(index)));
		
		findSubsetsString(current, str, index + 1);
		
		//BAcktrack 
		
		current.remove(current.size() - 1);
		
		//Exclude current character		
		findSubsetsString(current, str, index + 1);
		
		
	}
	
	public static void main(String[] args) {
		String s = "abc";
		
		findSubsetsString(new ArrayList<>(), s, 0);
	}

}
