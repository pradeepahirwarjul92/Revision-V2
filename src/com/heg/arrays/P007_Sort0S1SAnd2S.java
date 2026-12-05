package com.heg.arrays;

import java.util.Arrays;

public class P007_Sort0S1SAnd2S {
	 public static void sort012(int[] arr) {

	        int low = 0;
	        int mid = 0;
	        int high = arr.length - 1;

	        while (mid <= high) {

	            if (arr[mid] == 0) {

	                // Move 0 to the left
	                int temp = arr[low];
	                arr[low] = arr[mid];
	                arr[mid] = temp;

	                low++;
	                mid++;

	            } else if (arr[mid] == 1) {

	                // 1 is already in the correct region
	                mid++;

	            } else {

	                // Move 2 to the right
	                int temp = arr[mid];
	                arr[mid] = arr[high];
	                arr[high] = temp;

	                high--;
	            }
	        }
	    }

	    public static void main(String[] args) {

	        int[] arr = {2, 0, 2, 1, 1, 0};

	        sort012(arr);

	        System.out.println(Arrays.toString(arr));
	    }
}
