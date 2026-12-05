package com.heg.twoPointers;

import java.util.Arrays;

public class P010_PairClosestToTarget {

	public static int[] pairClosest(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;

        int bestDiff = Integer.MAX_VALUE;

        int first = -1;
        int second = -1;

        while (left < right) {

            int sum = arr[left] + arr[right];

            int diff = (int) Math.abs((long) sum - target);

            // Update closest pair
            if (diff < bestDiff) {

                bestDiff = diff;

                first = arr[left];
                second = arr[right];
            }

            // Exact target found
            if (sum == target) {
                break;
            }

            // Move pointers
            else if (sum < target) {
                left++;
            }

            else {
                right--;
            }
        }

        return new int[]{first, second};
    }

    public static void main(String[] args) {

        int[] arr = {1, 3, 4, 7, 10};

        int target = 15;

        int[] result = pairClosest(arr, target);

        System.out.println(Arrays.toString(result));
    }
}
