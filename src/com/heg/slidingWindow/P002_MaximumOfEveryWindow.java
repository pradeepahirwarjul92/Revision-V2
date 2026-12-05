package com.heg.slidingWindow;

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

public class P002_MaximumOfEveryWindow {

	public static int[] test(int[] arr, int k) {

		int n = arr.length;

		if (k <= 0 || k > n) {
			return new int[0];
		}

		int result[] = new int[n - k + 1];
		Deque<Integer> dq = new LinkedList<>();

		for (int i = 0; i < n; i++) {

			while (!dq.isEmpty() && dq.getFirst() <= i - k) {
				dq.removeFirst();
			}

			while (!dq.isEmpty() && arr[dq.getLast()] <= arr[i]) {
				dq.removeLast();
			}

			dq.addLast(i);

			if (i >= k - 1) {
				result[i - k + 1] = arr[dq.getFirst()];
			}

		}

		return result;
	}

	public static void main(String[] args) {

		int[] nums = { 1, 3, -1, -3, 5, 3, 6, 7 };

		int k = 3;

		int[] result = test(nums, k);

		System.out.println("Maximum of every window: " + Arrays.toString(result));
	}
}
