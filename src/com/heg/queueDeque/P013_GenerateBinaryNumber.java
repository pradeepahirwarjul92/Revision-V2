package com.heg.queueDeque;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class P013_GenerateBinaryNumber {

	public static List<String> generateBinary(int n) {

        List<String> result = new ArrayList<>();

        if (n <= 0) {
            return result;
        }

        Queue<String> queue = new LinkedList<>();

        // First binary number
        queue.offer("1");

        for (int i = 0; i < n; i++) {

            // Remove front element
            String current = queue.poll();

            // Store answer
            result.add(current);

            // Generate next binary numbers
            queue.offer(current + "0");

            queue.offer(current + "1");
        }

        return result;
    }

    public static void main(String[] args) {

        int n = 5;

        List<String> ans = generateBinary(n);

        System.out.println(ans);
    }
}
