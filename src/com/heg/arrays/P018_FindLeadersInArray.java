package com.heg.arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class P018_FindLeadersInArray {
	public static List<Integer> findLeaders(int[] arr) {

        List<Integer> leaders = new ArrayList<>();

        int maxRight = Integer.MIN_VALUE;

        // Traverse from right to left
        for (int i = arr.length - 1; i >= 0; i--) {

            if (arr[i] >= maxRight) {

                leaders.add(arr[i]);

                maxRight = arr[i];
            }
        }

        // Reverse to get original order
        Collections.reverse(leaders);

        return leaders;
    }

    public static void main(String[] args) {

        int[] arr = {16, 17, 4, 3, 5, 2};

        List<Integer> result = findLeaders(arr);

        System.out.println("Leaders: " + result);
    }
}
