package com.heg.arrays;

public class P026_SecondLargestElement {
	public static int secondLargest(int[] arr) {

        if (arr == null || arr.length < 2) {
            return -1;
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {

            if (num > largest) {

                secondLargest = largest;
                largest = num;

            } else if (num < largest && num > secondLargest) {

                secondLargest = num;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            return -1;
        }

        return secondLargest;
    }

    public static void main(String[] args) {

        int[] arr = {12, 35, 1, 10, 34, 1};

        int result = secondLargest(arr);

        System.out.println("Second Largest: " + result);
    }
}
