package com.heg.twoPointers;

import java.util.Arrays;

public class P013_PartitionArray {

	public static void partition(int[] arr, int pivot) {

		int left = 0;
		int right = arr.length - 1;

		while (left < right) {

			// Find element on left that belongs on right
			while (left < right && arr[left] < pivot) {
				left++;
			}

			// Find element on right that belongs on left
			while (left < right && arr[right] >= pivot) {
				right--;
			}

			// Swap misplaced elements
			if (left < right) {
				int temp = arr[left];
				arr[left] = arr[right];
				arr[right] = temp;

				left++;
				right--;
			}
		}
	}

	public static void main(String[] args) {

		int[] arr = { 9, 3, 7, 2, 8, 1 };
		int pivot = 5;

		partition(arr, pivot);

		System.out.println(Arrays.toString(arr));
	}
}
