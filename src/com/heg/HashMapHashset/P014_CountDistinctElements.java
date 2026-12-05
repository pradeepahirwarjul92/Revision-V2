package com.heg.HashMapHashset;

import java.util.HashSet;

public class P014_CountDistinctElements {
	public static int countDistinct(int[] arr) {

		HashSet<Integer> set = new HashSet<>();

		for (int num : arr) {
			set.add(num);
		}

		return set.size();
	}

	public static void main(String[] args) {

		int[] arr = { 1, 2, 2, 3, 4, 4, 5 };

		System.out.println(countDistinct(arr));
	}
}
