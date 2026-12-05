package com.heg.strings;

public class P015_StringCompression {
	public static int compress(char[] chars) {

        int write = 0;
        int i = 0;

        while (i < chars.length) {

            char current = chars[i];

            int count = 0;

            // Count consecutive occurrences
            while (i < chars.length &&
                   chars[i] == current) {

                count++;
                i++;
            }

            // Write the character
            chars[write] = current;
            write++;

            // Write count if greater than 1
            if (count > 1) {

                String countStr = String.valueOf(count);

                for (int j = 0; j < countStr.length(); j++) {

                    chars[write] = countStr.charAt(j);
                    write++;
                }
            }
        }

        return write;
    }

    public static void main(String[] args) {

        char[] chars = {
            'a', 'a', 'b', 'b', 'c', 'c', 'c'
        };

        int length = compress(chars);

        System.out.println("Length: " + length);

        for (int i = 0; i < length; i++) {
            System.out.print(chars[i] + " ");
        }
    }
}
