package com.heg.HashMapHashset;

import java.util.HashSet;

public class P015_PairWithGivenDifference {

	public static boolean hasPair(int[] arr, int k) {

		HashSet<Integer> set = new HashSet<>();

		k = Math.abs(k);

		for (int num : arr) {

			// Check whether either matching value exists
			if (set.contains(num - k) || set.contains(num + k)) {

				return true;
			}

			// Store current element
			set.add(num);
		}

		return false;
	}

	public static void main(String[] args) {

		int[] arr = { 5, 20, 3, 2, 50, 80 };
		int k = 78;

		System.out.println(hasPair(arr, k));
	}
}
