package com.heg.searching;

public class P003_RecursiveBinarySearch {

	 public static int binarySearch(
		        int[] arr, int low, int high, int target
		    ) {

		        if (low > high) {
		            return -1;
		        }

		        int mid = low + (high - low) / 2;

		        if (arr[mid] == target) {
		            return mid;
		        }

		        if (arr[mid] < target) {
		            return binarySearch(arr, mid + 1, high, target);
		        }

		        return binarySearch(arr, low, mid - 1, target);
		    }

		    public static void main(String[] args) {

		        int[] arr = {10, 20, 30, 40, 50};

		        System.out.println(
		            binarySearch(arr, 0, arr.length - 1, 40)
		        );
		    }
}
