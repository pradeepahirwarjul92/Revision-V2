package com.heg.queueDeque;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class P004_FirstNegativeInEveryWindow {
	 public static List<Integer> firstNegative(int[] arr, int k) {

	        List<Integer> result = new ArrayList<>();

	        if (arr == null || k <= 0 || k > arr.length) {
	            return result;
	        }

	        Queue<Integer> queue = new LinkedList<>();

	        for (int i = 0; i < arr.length; i++) {

	            // Store index of negative number
	            if (arr[i] < 0) {
	                queue.add(i);
	            }

	            // Process when window size becomes k
	            if (i >= k - 1) {

	                // Remove elements outside current window
	                while (!queue.isEmpty() &&
	                       queue.peek() <= i - k) {
	                    queue.poll();
	                }

	                // Get first negative number
	                if (queue.isEmpty()) {
	                    result.add(0);
	                } else {
	                    result.add(arr[queue.peek()]);
	                }
	            }
	        }

	        return result;
	    }

	    public static void main(String[] args) {

	        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};

	        int k = 3;

	        System.out.println(firstNegative(arr, k));
	    }
}
