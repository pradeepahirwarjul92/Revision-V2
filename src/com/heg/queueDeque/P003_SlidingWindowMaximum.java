package com.heg.queueDeque;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class P003_SlidingWindowMaximum {

	public static int[] maxSlidingWindow(int[] nums, int k) {

        if (nums == null || k <= 0 || k > nums.length) {
            return new int[0];
        }

        Deque<Integer> deque = new ArrayDeque<>();

        int n = nums.length;
        int[] result = new int[n - k + 1];

        for (int i = 0; i < n; i++) {

            // Step 1: Remove indices outside the window
            while (!deque.isEmpty() &&
                   deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            // Step 2: Remove smaller elements from the back
            while (!deque.isEmpty() &&
                   nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }

            // Step 3: Add current index
            deque.offerLast(i);

            // Step 4: Store maximum when window is complete
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        int[] result = maxSlidingWindow(nums, k);

        System.out.println(Arrays.toString(result));
    }
}
