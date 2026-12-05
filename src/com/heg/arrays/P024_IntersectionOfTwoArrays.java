package com.heg.arrays;

import java.util.ArrayList;
import java.util.List;

public class P024_IntersectionOfTwoArrays {
	public static List<Integer> intersection(int[] arr1, int[] arr2) {

        List<Integer> result = new ArrayList<>();

        int i = 0, j = 0;

        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] < arr2[j]) {
                i++;
            }

            else if (arr1[i] > arr2[j]) {
                j++;
            }

            else {
                result.add(arr1[i]);

                i++;
                j++;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 2, 3, 4, 5};
        int[] arr2 = {2, 2, 3, 5, 6};

        List<Integer> result = intersection(arr1, arr2);

        System.out.println("Intersection: " + result);
    }
}
