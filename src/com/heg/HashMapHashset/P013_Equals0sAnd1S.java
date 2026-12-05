package com.heg.HashMapHashset;

import java.util.HashMap;

public class P013_Equals0sAnd1S {
	public static int countSubarrays(int[] arr) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int prefixSum = 0;
        int count = 0;

        // Empty prefix sum occurs once
        map.put(0, 1);

        for (int num : arr) {

            // Convert 0 to -1
            if (num == 0) {
                prefixSum -= 1;
            } else {
                prefixSum += 1;
            }

            // Count previous occurrences
            count += map.getOrDefault(prefixSum, 0);

            // Store current prefix sum
            map.put(
                prefixSum,
                map.getOrDefault(prefixSum, 0) + 1
            );
        }

        return count;
    }

    public static void main(String[] args) {

        int[] arr = {0, 1, 0, 1};

        System.out.println(countSubarrays(arr));
    }
}
