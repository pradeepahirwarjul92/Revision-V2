package com.heg.HashMapHashset;

import java.util.HashMap;

public class P004_SubarraySumEqualsK {
	public static int subarraySum(int[] nums, int k) {

		HashMap<Integer, Integer> map = new HashMap<>();

		// Initially, prefix sum 0 occurs once
		map.put(0, 1);

		int prefixSum = 0;
		int count = 0;

		for (int num : nums) {

			prefixSum += num;

			int remove = prefixSum - k;

			if (map.containsKey(remove)) {
				count += map.get(remove);
			}

			map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
		}

		return count;
	}

	public static void main(String[] args) {

		int[] nums = { 1, 2, 3 };
		int k = 3;

		System.out.println(subarraySum(nums, k));
	}
}
