package com.heg.strings;

public class P002_ReverseWordInString {
	public static String reverseWords(String s) {

        // Remove leading/trailing spaces
        // and split using one or more spaces
        String[] words = s.trim().split("\\s+");

        StringBuilder result = new StringBuilder();

        // Traverse words in reverse order
        for (int i = words.length - 1; i >= 0; i--) {

            result.append(words[i]);

            if (i > 0) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        String s = "the sky is blue";

        System.out.println(reverseWords(s));
    }
}
