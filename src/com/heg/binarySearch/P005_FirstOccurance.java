package com.heg.binarySearch;

public class P005_FirstOccurance {

	public static int firstOccurance(int[] arr, int key) {
		int first = 0;
		int last = arr.length - 1;
		int result = -1;

		while (first <= last) {
			int mid = first + (last - first) / 2;
			if (arr[mid] == key) {
				result = mid;
				last = mid - 1;
			} else if (arr[mid] < key) {
				first = mid + 1;
			} else {
				last = mid - 1;
			}
		}
		return result;
	}

	public static void main(String[] args) {

		int arr[] = { 10, 20, 30, 30, 30, 40, 50, 60 };

		int key = 30;

		System.out.println("First occurrence: " + firstOccurance(arr, key));

	}
}
