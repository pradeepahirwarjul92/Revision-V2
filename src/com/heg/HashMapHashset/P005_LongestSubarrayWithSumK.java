package com.heg.HashMapHashset;

import java.util.HashMap;

public class P005_LongestSubarrayWithSumK {
	public static int longestSubarray(int[] arr, int k) {

		HashMap<Integer, Integer> map = new HashMap<>();

		int prefixSum = 0;
		int maxLength = 0;

		for (int i = 0; i < arr.length; i++) {

			prefixSum += arr[i];

			// Case 1: Subarray starts from index 0
			if (prefixSum == k) {
				maxLength = i + 1;
			}

			// Case 2: Check previous prefix sum
			int remove = prefixSum - k;

			if (map.containsKey(remove)) {

				int length = i - map.get(remove);

				maxLength = Math.max(maxLength, length);
			}

			// Store first occurrence only
			if (!map.containsKey(prefixSum)) {
				map.put(prefixSum, i);
			}
		}

		return maxLength;
	}

	public static void main(String[] args) {

		int[] arr = { 10, 5, 2, 7, 1, 9 };
		int k = 15;

		System.out.println(longestSubarray(arr, k));
	}
}
