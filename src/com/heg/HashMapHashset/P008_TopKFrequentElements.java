package com.heg.HashMapHashset;

import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;

public class P008_TopKFrequentElements {
	public static int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Count frequency
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Create Max Heap
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(
                (a, b) -> map.get(b) - map.get(a)
            );

        // Step 3: Add elements to heap
        pq.addAll(map.keySet());

        // Step 4: Get top K elements
        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = pq.poll();
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;

        System.out.println(
            Arrays.toString(topKFrequent(nums, k))
        );
    }
}
