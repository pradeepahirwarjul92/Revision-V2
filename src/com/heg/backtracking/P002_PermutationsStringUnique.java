package com.heg.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P002_PermutationsStringUnique {
	
	public static void findPermutation(List<Character> current, char[] arr, boolean[] used) {
		
		if(current.size() == arr.length) {
			System.out.println(current);
			return;
		}
		
		for(int i =0; i<arr.length ; i++) {
			
			if(used[i]) {
				continue;
			}
			
			//skip duplicate characters
			if(i > 0 && arr[i] == arr[i -1] && !used[i - 1]) {
				continue;
			}
			
			current.add(arr[i]);
			used[i] =true;
			
			
			//Recusrsice call
			
			findPermutation(current, arr, used);
			
			//backtrack
			current.remove(current.size() - 1);
			used[i] = false;
			
		}
		
	}
	
	public static void main(String[] args) {
		String str = "AAB";
		char[] arr = str.toCharArray();
		
		Arrays.sort(arr);
		
		findPermutation(
				new ArrayList(),
				arr,
				new boolean[arr.length]);
	}

}
