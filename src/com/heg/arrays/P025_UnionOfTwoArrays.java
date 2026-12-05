package com.heg.arrays;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class P025_UnionOfTwoArrays {
	public static List<Integer> findUnion(int[] arr1, int[] arr2) {

        Set<Integer> set = new LinkedHashSet<>();

        // Add elements of first array
        for (int num : arr1) {
            set.add(num);
        }

        // Add elements of second array
        for (int num : arr2) {
            set.add(num);
        }

        return new ArrayList<>(set);
    }

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {1, 2, 3, 6, 7};

        List<Integer> result = findUnion(arr1, arr2);

        System.out.println("Union: " + result);
    }
}
