package com.heg.HashMapHashset;

import java.util.HashMap;

public class P010_CountPairsWithGivenSum {

	public static int countPairs(int[] arr, int k) {

		HashMap<Integer, Integer> map = new HashMap<>();

		int count = 0;

		for (int num : arr) {

			int complement = k - num;

			// Check if complement exists
			if (map.containsKey(complement)) {
				count += map.get(complement);
			}

			// Store current number frequency
			map.put(num, map.getOrDefault(num, 0) + 1);
		}

		return count;
	}

	public static void main(String[] args) {

		int[] arr = { 1, 5, 7, -1, 5 };
		int k = 6;

		System.out.println(countPairs(arr, k));
	}
}
