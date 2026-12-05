package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P001_SubsetsInteger {

	public static List<List<Integer>> findSubsetsV1(
			List<Integer> current , 
			int[] arr, 
			int index){
		
		List<List<Integer>> result = new ArrayList();
		//Base condition
		
		if(index == arr.length) {
			result.add(new ArrayList(current));
			return result;
		}
		
		//take element
		
		current.add(arr[index]);
		
		result.addAll(findSubsetsV1(current, arr, index +1 ));
		
		//backtrack
		
		current.remove(current.size() - 1);
		
		//exclude current element
		
		result.addAll(findSubsetsV1(current, arr, index + 1));
		
		return result;
		
		
		
	}
	
	
	public static void findSubsets(
			List<Integer> current,
			int[] arr, 
			int index) {
		
		//Base condition
		if(index == arr.length) {
			System.out.println(current);
			return;
		}
		
		//Include current element
		current.add(arr[index]);
		
		findSubsets(current, arr, index + 1);
		
		//backtrack 
		current.remove(current.size() - 1);
		
		//Exclude current element
		findSubsets(current, arr, index + 1);
		
	}
	


	
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3 };

		findSubsets(new ArrayList(), arr, 0);
		
		System.out.println("--------------------------");
		
		List<List<Integer>> result = findSubsetsV1(new ArrayList<>(), arr, 0);
		System.out.println(result);
	}

}
