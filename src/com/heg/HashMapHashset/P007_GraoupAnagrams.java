package com.heg.HashMapHashset;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class P007_GraoupAnagrams {
	public static List<List<String>> groupAnagrams(String[] strs) {

		HashMap<String, List<String>> map = new HashMap<>();

		for (String str : strs) {

			// Convert string into character array
			char[] chars = str.toCharArray();

			// Sort characters
			Arrays.sort(chars);

			// Create sorted string as key
			String key = new String(chars);

			// Add original string to corresponding group
			map.putIfAbsent(key, new ArrayList<>());

			map.get(key).add(str);
		}

		return new ArrayList<>(map.values());
	}

	public static void main(String[] args) {

		String[] strs = { "eat", "tea", "tan", "ate", "nat", "bat" };

		System.out.println(groupAnagrams(strs));
	}
}
