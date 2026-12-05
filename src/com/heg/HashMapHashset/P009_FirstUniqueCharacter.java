package com.heg.HashMapHashset;

import java.util.HashMap;

public class P009_FirstUniqueCharacter {
	public static char firstUnique(String str) {

		HashMap<Character, Integer> map = new HashMap<>();

		// Step 1: Count character frequency
		for (char ch : str.toCharArray()) {

			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		// Step 2: Find first non-repeating character
		for (char ch : str.toCharArray()) {

			if (map.get(ch) == 1) {
				return ch;
			}
		}

		return '\0';
	}

	public static void main(String[] args) {

		String str = "leetcode";

		char result = firstUnique(str);

		if (result == '\0') {
			System.out.println("No unique character found");
		} else {
			System.out.println(result);
		}
	}
}
