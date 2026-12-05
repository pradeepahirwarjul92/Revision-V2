package com.heg.binarySearch;

public class P025_MedianOfTwoSortedArray {


    public static double findMedianSortedArrays(int[] arr1, int[] arr2) {

        // Always perform binary search on smaller array
        if (arr1.length > arr2.length) {
            return findMedianSortedArrays(arr2, arr1);
        }

        int n = arr1.length;
        int m = arr2.length;

        int first = 0;
        int last = n;

        while (first <= last) {

            int cut1 = first + (last - first) / 2;
            int cut2 = (n + m + 1) / 2 - cut1;

            int left1 = (cut1 == 0) ? Integer.MIN_VALUE : arr1[cut1 - 1];
            int right1 = (cut1 == n) ? Integer.MAX_VALUE : arr1[cut1];

            int left2 = (cut2 == 0) ? Integer.MIN_VALUE : arr2[cut2 - 1];
            int right2 = (cut2 == m) ? Integer.MAX_VALUE : arr2[cut2];

            // Check whether correct partition is found
            if (left1 <= right2 && left2 <= right1) {

                // Odd total elements
                if ((n + m) % 2 != 0) {
                    return Math.max(left1, left2);
                }

                // Even total elements
                return ((double) Math.max(left1, left2)
                        + Math.min(right1, right2)) / 2;
            }

            else if (left1 > right2) {
                last = cut1 - 1;
            }

            else {
                first = cut1 + 1;
            }
        }

        return 0.0;
    }

    public static void main(String[] args) {

        int arr1[] = {1, 3};
        int arr2[] = {2};

        System.out.println(findMedianSortedArrays(arr1, arr2));
    }
}
