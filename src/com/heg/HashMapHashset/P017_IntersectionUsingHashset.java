package com.heg.HashMapHashset;

import java.util.Arrays;
import java.util.HashSet;

public class P017_IntersectionUsingHashset {
	public static int[] intersection(int[] arr1, int[] arr2) {

		HashSet<Integer> set = new HashSet<>();

		// Step 1: Store elements of first array
		for (int num : arr1) {
			set.add(num);
		}

		// Step 2: Find common elements
		HashSet<Integer> result = new HashSet<>();

		for (int num : arr2) {

			if (set.contains(num)) {
				result.add(num);
			}
		}

		// Step 3: Convert HashSet to int array
		int[] ans = new int[result.size()];

		int i = 0;

		for (int num : result) {
			ans[i++] = num;
		}

		return ans;
	}

	public static void main(String[] args) {

		int[] arr1 = { 1, 2, 2, 3, 4 };
		int[] arr2 = { 2, 2, 3, 5, 6 };

		System.out.println(Arrays.toString(intersection(arr1, arr2)));
	}
}
