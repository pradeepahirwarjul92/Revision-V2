package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P005_CombinationSum_I_Integer {

	public static void findCombination(
			List<Integer> current, 
			int[] arr, 
			int start , 
			int target) {
		
		//Base condistion		
		if(target ==0) {
			System.out.println(current);
			return;
		}
		
		
		//Try every element
		
		for(int i = start; i < arr.length ; i++) {
			
			// Pruning
			if(arr[i] > target) {
				continue;
			}
			
			
			//Choose 
			current.add(arr[i]);
			
			//Recursive call 
			
			findCombination(current, arr, i, target - arr[i]);
			
			//backtrack
			current.remove(current.size() - 1);
			
		}
		
		
	}
	
	public static void main(String[] args) {
		int[] arr = { 2, 3, 6, 7 };
		int target = 7;
		
		findCombination(
				new ArrayList(), 
				arr, 
				0 , 
				target);
		
	}

}
