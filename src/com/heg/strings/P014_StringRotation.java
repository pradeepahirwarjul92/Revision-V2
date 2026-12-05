package com.heg.strings;

public class P014_StringRotation {
	public static boolean isRotation(String s1, String s2) {

        // Lengths must be equal
        if (s1.length() != s2.length()) {
            return false;
        }

        // Concatenate s1 with itself
        String combined = s1 + s1;

        // Check whether s2 is present
        return combined.contains(s2);
    }

    public static void main(String[] args) {

        String s1 = "abcd";
        String s2 = "cdab";

        System.out.println(isRotation(s1, s2));
    }
}
