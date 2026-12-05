package com.heg.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P009_MergeIntervals {
	 public static int[][] merge(int[][] intervals) {

	        // Step 1: Sort by starting point
	        Arrays.sort(intervals,
	            (a, b) -> Integer.compare(a[0], b[0]));

	        List<int[]> result = new ArrayList<>();

	        // Step 2: Traverse intervals
	        for (int[] interval : intervals) {

	            // No overlap: add a new interval
	            if (result.isEmpty() ||
	                interval[0] > result.get(result.size() - 1)[1]) {

	                result.add(new int[]{
	                    interval[0], interval[1]
	                });

	            } else {

	                // Overlap: extend the last interval
	                int[] last = result.get(result.size() - 1);

	                last[1] = Math.max(last[1], interval[1]);
	            }
	        }

	        return result.toArray(new int[result.size()][]);
	    }

	    public static void main(String[] args) {

	        int[][] intervals = {
	            {1, 3},
	            {2, 6},
	            {8, 10},
	            {15, 18}
	        };

	        int[][] ans = merge(intervals);

	        System.out.println("Merged Intervals:");

	        for (int[] interval : ans) {
	            System.out.println(
	                "[" + interval[0] + ", " + interval[1] + "]"
	            );
	        }
	    }
}
