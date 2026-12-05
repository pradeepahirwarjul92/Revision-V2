package com.heg.arrays;

import java.util.Arrays;

public class P006_RotateArrayLeftRight {
	 public static void rotateRight(int[] arr, int k) {

	        int n = arr.length;

	        if (n == 0) {
	            return;
	        }

	        k = k % n;

	        // Step 1: Reverse entire array
	        reverse(arr, 0, n - 1);

	        // Step 2: Reverse first k elements
	        reverse(arr, 0, k - 1);

	        // Step 3: Reverse remaining elements
	       reverse(arr, k, n - 1);
	    }
	 
	 
	 public static void rotateLeft(int[] arr, int k) {

	        int n = arr.length;

	        if (n == 0) {
	            return;
	        }

	        k = k % n;
	        

	       

	        // Step 1: Reverse first k elements
	        reverse(arr, 0, k - 1);
	        
	        // Step 2: Reverse remaining elements
		       reverse(arr, k, n - 1);
		       
	        // Step 2: Reverse entire array
	        reverse(arr, 0, n - 1);

	      
	    }

	    public static void reverse(int[] arr, int left, int right) {

	        while (left < right) {

	            int temp = arr[left];
	            arr[left] = arr[right];
	            arr[right] = temp;

	            left++;
	            right--;
	        }
	    }

	    public static void main(String[] args) {

	        int[] arr = {1, 2, 3, 4, 5};

	        int k = 2;
	        
	        int[] arr1 = {1, 2, 3, 4, 5};

	        int k1 = 2;

	        rotateRight(arr1, k1);

	        System.out.println(Arrays.toString(arr1));
	        
	        
	        rotateLeft(arr, k);

	        System.out.println(Arrays.toString(arr));
	    }
}
