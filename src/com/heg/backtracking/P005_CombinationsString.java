package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P005_CombinationsString {
	
	 public static void findCombinations(
	            List<Character> current,
	            char[] arr,
	            int start,
	            int r) {

	        // Base condition
	        if (current.size() == r) {
	            System.out.println(current);
	            return;
	        }

	        // Try every character
	        for (int i = start; i < arr.length; i++) {

	            // Choose
	            current.add(arr[i]);

	            // Recursive call
	            findCombinations(current, arr, i + 1, r);

	            // Backtrack
	            current.remove(current.size() - 1);
	        }
	    }
	
	public static void main(String[] args) {

	        String str = "ABC";
	        char[] arr = str.toCharArray();

	        int r = 2;

	        findCombinations(
	                new ArrayList<>(),
	                arr,
	                0,
	                r
	        );
	    }
	 
	 
	 
}
