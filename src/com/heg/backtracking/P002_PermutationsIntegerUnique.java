package com.heg.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P002_PermutationsIntegerUnique {

	public static void findPermutations(
			List<Integer> current, 
			int[] arr, 
			boolean [] used) {
		
		if(arr.length == current.size()) {
			System.out.println(current);
			return;
		}
		
		for(int i = 0; i< arr.length ; i++) {
			
			if(used[i]) {
				continue;
			}
			
			
			
			//skip duplicates
			
			if(i > 0 && arr[i] == arr[i -1 ] && !used[i -1] ) {
				continue;
			}
			
			
			current.add(arr[i]);
			used[i] = true;
			
			findPermutations(current, arr, used);
			
			//backtrack
			current.remove(current.size() - 1);
			used[i] =false;
			
		}
		
	}
	
	public static void main(String[] args) {
		int[] arr = { 1, 2, 1 };
		
		Arrays.sort(arr);
		
		findPermutations(
				new ArrayList(), 
				arr, 
				new boolean[arr.length]);
	}
}
