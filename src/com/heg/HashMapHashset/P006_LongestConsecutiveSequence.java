package com.heg.HashMapHashset;

import java.util.HashSet;

public class P006_LongestConsecutiveSequence {
	public static int longestConsecutive(int[] arr) {

		HashSet<Integer> set = new HashSet<>();

		// Store all elements in HashSet
		for (int num : arr) {
			set.add(num);
		}

		int longest = 0;

		for (int num : set) {

			// Check if num is the starting element
			if (!set.contains(num - 1)) {

				int currentNum = num;
				int count = 1;

				// Find consecutive elements
				while (set.contains(currentNum + 1)) {

					currentNum++;
					count++;
				}

				longest = Math.max(longest, count);
			}
		}

		return longest;
	}

	public static void main(String[] args) {

		int[] arr = { 100, 4, 200, 1, 3, 2 };

		System.out.println(longestConsecutive(arr));
	}
}
