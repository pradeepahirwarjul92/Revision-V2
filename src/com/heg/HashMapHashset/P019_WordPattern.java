package com.heg.HashMapHashset;

import java.util.HashMap;

public class P019_WordPattern {
	public static boolean wordPattern(String pattern, String s) {

		String[] words = s.split(" ");

		if (pattern.length() != words.length) {
			return false;
		}

		HashMap<Character, String> map1 = new HashMap<>();
		HashMap<String, Character> map2 = new HashMap<>();

		for (int i = 0; i < pattern.length(); i++) {

			char ch = pattern.charAt(i);
			String word = words[i];

			// Check character to word mapping
			if (map1.containsKey(ch)) {

				if (!map1.get(ch).equals(word)) {
					return false;
				}

			} else {
				map1.put(ch, word);
			}

			// Check word to character mapping
			if (map2.containsKey(word)) {

				if (map2.get(word) != ch) {
					return false;
				}

			} else {
				map2.put(word, ch);
			}
		}

		return true;
	}

	public static void main(String[] args) {

		String pattern = "abba";
		String s = "dog cat cat dog";

		System.out.println(wordPattern(pattern, s));
	}
}
