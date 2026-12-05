package com.heg.HashMapHashset;

import java.util.Arrays;
import java.util.HashMap;

public class P018_FrequencySort {
	public static int[] frequencySort(int[] arr) {

		HashMap<Integer, Integer> map = new HashMap<>();

		// Step 1: Count frequency
		for (int num : arr) {
			map.put(num, map.getOrDefault(num, 0) + 1);
		}

		// Step 2: Convert array to Integer array
		Integer[] nums = new Integer[arr.length];

		for (int i = 0; i < arr.length; i++) {
			nums[i] = arr[i];
		}

		// Step 3: Sort using frequency
		Arrays.sort(nums, (a, b) -> {

			int freqCompare = Integer.compare(map.get(b), map.get(a));

			if (freqCompare != 0) {
				return freqCompare;
			}

			// Smaller number first when frequencies tie
			return Integer.compare(a, b);
		});

		// Step 4: Convert back to int[]
		for (int i = 0; i < arr.length; i++) {
			arr[i] = nums[i];
		}

		return arr;
	}

	public static void main(String[] args) {

		int[] arr = { 4, 4, 1, 2, 2, 2, 3, 3 };

		System.out.println(Arrays.toString(frequencySort(arr)));
	}
}
