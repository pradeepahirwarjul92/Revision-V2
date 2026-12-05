package com.heg.binarySearch;

public class P004_CeilingOfNumber {

	public static int ceiling(int[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            } 
            else if (arr[mid] < target) {
                low = mid + 1;
            } 
            else {
                high = mid - 1;
            }
        }

        if (low < arr.length) {
            return arr[low];
        }

        return -1;
    }
	
	 public static void main(String[] args) {

	        int[] arr = {2, 3, 5, 9, 14, 16, 18};
	        int target = 15;

	        System.out.println(ceiling(arr, target));
	    }
}
