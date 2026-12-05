package com.heg.twoPointers;

public class P014_ReverseVowels {

    // Check whether character is a vowel
    public static boolean isVowel(char ch) {

        ch = Character.toLowerCase(ch);

        return ch == 'a' || ch == 'e' ||
               ch == 'i' || ch == 'o' ||
               ch == 'u';
    }

    public static String reverseVowels(String s) {

        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            // Find vowel from left side
            while (left < right && !isVowel(arr[left])) {
                left++;
            }

            // Find vowel from right side
            while (left < right && !isVowel(arr[right])) {
                right--;
            }

            // Swap vowels
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            // Move both pointers
            left++;
            right--;
        }

        return new String(arr);
    }

    public static void main(String[] args) {

        String s = "hello";

        System.out.println(reverseVowels(s));
    }
}
