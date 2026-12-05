package com.heg.binarySearch;

public class P011_MinimumInRotateSortedArray {

	public static int findMin(int[] arr) {
		int first = 0;
		int last = arr.length - 1;

		while (first < last) {
			
			int mid = first + (last - first) / 2;

			// Right half is sorted
			if (arr[mid] > arr[last]) {
				first = mid + 1;
			} else {
				last = mid;
			}

		}
		return arr[first];
	}

	public static void main(String[] args) {
		int arr[] = { 40, 50, 60, 70, 10, 20, 30 };

		System.out.println("Minimum element: " + findMin(arr));
	}

}
