package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P005_CombinationsInteger {

	public static void findCombination(
			List<Integer> current,
			int[] arr, 
			int start, 
			int r) {
		
		
		//Base condition
		if(current.size() == r) {
			System.out.println(current);
			return;
		}
		
		//Try every elements
		
		for(int i = start; i< arr.length ; i++) {
			
			//choose
			current.add(arr[i]);
			
			//Recursive call
			findCombination(current, arr, i + 1, r);
			
			//backtrack
			current.remove(current.size() - 1);
			
		}
		
	}
	
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3 };
		int r = 2;
		
		findCombination(
				new ArrayList(), 
				arr, 
				0,
				r);
	}
	

}
