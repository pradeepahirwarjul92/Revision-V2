package com.heg.HashMapHashset;

import java.util.HashMap;

public class P012_LongestZeroSumSubarray {
	public static int longestZeroSum(int[] arr) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int prefixSum = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {

            prefixSum += arr[i];

            // Case 1: Subarray starts from index 0
            if (prefixSum == 0) {
                maxLength = i + 1;
            }

            // Case 2: Prefix sum already exists
            if (map.containsKey(prefixSum)) {

                int length = i - map.get(prefixSum);

                maxLength = Math.max(maxLength, length);

            } else {

                // Store first occurrence only
                map.put(prefixSum, i);
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {

        int[] arr = {15, -2, 2, -8, 1, 7, 10};

        System.out.println(longestZeroSum(arr));
    }
}
