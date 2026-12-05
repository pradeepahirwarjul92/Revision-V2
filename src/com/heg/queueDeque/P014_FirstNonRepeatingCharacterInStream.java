package com.heg.queueDeque;

import java.util.LinkedList;
import java.util.Queue;

public class P014_FirstNonRepeatingCharacterInStream {

	 public static String firstNonRepeating(String stream) {

	        Queue<Character> queue = new LinkedList<>();

	        int[] freq = new int[26];

	        StringBuilder result = new StringBuilder();

	        for (char ch : stream.toCharArray()) {

	            // Increase frequency
	            freq[ch - 'a']++;

	            // Add character to queue
	            queue.offer(ch);

	            // Remove repeating characters from front
	            while (!queue.isEmpty() &&
	                   freq[queue.peek() - 'a'] > 1) {

	                queue.poll();
	            }

	            // Find first non-repeating character
	            if (queue.isEmpty()) {

	                result.append('#');

	            } else {

	                result.append(queue.peek());
	            }
	        }

	        return result.toString();
	    }

	    public static void main(String[] args) {

	        String stream = "aabc";

	        String ans = firstNonRepeating(stream);

	        System.out.println("Output: " + ans);
	    }
}
