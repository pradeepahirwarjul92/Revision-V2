package com.heg.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P005_CombinationSum_II_Integer {

	public static void findCombinations(
            List<Integer> current,
            int[] arr,
            int start,
            int target) {

        // Base condition
        if (target == 0) {
            System.out.println(current);
            return;
        }

        for (int i = start; i < arr.length; i++) {

            // Skip duplicate elements at the same level
            if (i > start && arr[i] == arr[i - 1]) {
                continue;
            }

            // Since array is sorted
            if (arr[i] > target) {
                break;
            }

            // Choose
            current.add(arr[i]);

            // Recursive call
            // i + 1 means element cannot be reused
            findCombinations(
                    current,
                    arr,
                    i + 1,
                    target - arr[i]
            );

            // Backtrack
            current.remove(current.size() - 1);
        }
    }
	
	
	   public static void main(String[] args) {

	        int[] arr = {10, 1, 2, 7, 6, 1, 5};
	        int target = 8;

	        Arrays.sort(arr);

	        findCombinations(
	                new ArrayList<>(),
	                arr,
	                0,
	                target
	        );
	    }
}
