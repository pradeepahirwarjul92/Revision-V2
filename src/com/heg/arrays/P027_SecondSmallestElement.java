package com.heg.arrays;

public class P027_SecondSmallestElement {
	public static int secondSmallest(int[] arr) {

        if (arr == null || arr.length < 2) {
            return -1;
        }

        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int num : arr) {

            if (num < smallest) {

                secondSmallest = smallest;
                smallest = num;

            } else if (num > smallest && num < secondSmallest) {

                secondSmallest = num;
            }
        }

        if (secondSmallest == Integer.MAX_VALUE) {
            return -1;
        }

        return secondSmallest;
    }

    public static void main(String[] args) {

        int[] arr = {12, 5, 1, 8, 1, 10};

        int result = secondSmallest(arr);

        System.out.println("Second Smallest: " + result);
    }
}
