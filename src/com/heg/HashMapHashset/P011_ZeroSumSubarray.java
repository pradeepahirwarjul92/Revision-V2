package com.heg.HashMapHashset;

import java.util.HashSet;

public class P011_ZeroSumSubarray {

	public static boolean hasZeroSumSubarray(int[] arr) {

		HashSet<Integer> set = new HashSet<>();

		int prefixSum = 0;

		for (int num : arr) {

			prefixSum += num;

			// Case 1: Prefix sum itself is zero
			if (prefixSum == 0) {
				return true;
			}

			// Case 2: Prefix sum already exists
			if (set.contains(prefixSum)) {
				return true;
			}

			set.add(prefixSum);
		}

		return false;
	}

	public static void main(String[] args) {

		int[] arr = { 4, 2, -3, 1, 6 };

		System.out.println(hasZeroSumSubarray(arr));
	}
}
