package com.heg.slidingWindow;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class P003_FirstNegativeNumberInEveryWindow {

	public static List<Integer> firstNegativeV1(int[] arr, int k) {

		List<Integer> result = new ArrayList<>();

		// Store indices of negative numbers
		Deque<Integer> queue = new ArrayDeque<>();

		int left = 0;

		for (int right = 0; right < arr.length; right++) {

			// Add negative number's index
			if (arr[right] < 0) {
				queue.addLast(right);
			}

			// Check when window size becomes k
			if (right - left + 1 == k) {

				// First negative number in current window
				if (!queue.isEmpty()) {
					result.add(arr[queue.getFirst()]);
				} else {
					result.add(0);
				}

				// Remove index if it is outside the window
				if (!queue.isEmpty() && queue.getFirst() == left) {
					queue.removeFirst();
				}

				// Slide window
				left++;
			}
		}

		return result;
	}

	
	
	public static void main(String[] args) {

		int[] arr = { 12, -1, -7, 8, -15, 30, 16, 28 };

		int k = 3;

		List<Integer> result = firstNegativeV1(arr, k);

		System.out.println("First negative numbers: " + result);
	}
}
