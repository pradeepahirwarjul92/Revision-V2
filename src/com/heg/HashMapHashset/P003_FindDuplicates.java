package com.heg.HashMapHashset;

import java.util.HashMap;
import java.util.Map;

public class P003_FindDuplicates {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 2, 4, 1, 5, 3 };

		HashMap<Integer, Integer> map = new HashMap<>();

		for (int num : arr) {

			map.put(num, map.getOrDefault(num, 0) + 1);
		}

		System.out.println("Duplicate elements:");

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

			if (entry.getValue() > 1) {
				System.out.println(entry.getKey());
			}
		}
	}
}
