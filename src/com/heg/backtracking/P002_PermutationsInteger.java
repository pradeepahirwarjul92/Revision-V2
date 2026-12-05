package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P002_PermutationsInteger {

	public static void findPermutations(
			List<Integer> current, 
			int[] arr, 
			boolean[] used) {
		
		//Base condistion
		
		if(current.size() == arr.length) {
			System.out.println(current);			
			return;
		}
		
		//try every elements
		for(int i =0; i < arr.length ; i++) {
			
			if(used[i]) {
				continue;
			}
			
			//choose 
			current.add(arr[i]);
			used[i] = true;
			
			//recursive call
			findPermutations(current, arr, used);
			
			//backtrack
			current.remove(current.size() - 1);
			used[i] = false;
			
			
		}
		
	}
	
	
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3 };
		
		findPermutations(new ArrayList<>(), 
				arr, 
				new boolean[arr.length]);
	}

}
