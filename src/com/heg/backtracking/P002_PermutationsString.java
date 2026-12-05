package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P002_PermutationsString {

    public static void findPermutations(
            List<String> current,
            String str,
            boolean[] used) {

        // Base condition
        if (current.size() == str.length()) {
            System.out.println(current);
            return;
        }

        // Try every character
        for (int i = 0; i < str.length(); i++) {

            if (used[i]) {
                continue;
            }

            // Choose
            used[i] = true;
            current.add(String.valueOf(str.charAt(i)));

            findPermutations(current, str, used);

            // Backtrack
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {

        String str = "abc";

        findPermutations(
                new ArrayList<>(),
                str,
                new boolean[str.length()]
        );
    }
}
