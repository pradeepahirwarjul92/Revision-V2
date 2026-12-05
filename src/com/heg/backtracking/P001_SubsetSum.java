package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P001_SubsetSum {

	public static void findSubsetsSum(
			List<Integer> current, 
			int[] arr , 
			int start, 
			int sum, 
			int target) {
		
		//Base condition
		if(sum == target) {
			System.out.println(current);
			return;
		}
		
		
		//try every elements
		for(int i = start; i < arr.length ; i++) {
			
			current.add(arr[i]);
			
			findSubsetsSum(current, arr, i+1, sum + arr[i], target);
			
			//backtrack
			current.remove(current.size() - 1);
			
		}
		
	}
	
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4 };
		int target = 5;

		findSubsetsSum(
				new ArrayList(), 
				arr, 
				0, 
				0, 
				target);

	}

}
