package com.heg.searching;

public class P002_BinarySearchDemo {

	public static int binarySearch(int[] arr, int key) {
		int first = 0;
		int last = arr.length - 1;

		while (first <= last) {
			int mid = first + (last - first) / 2;

			if (arr[mid] == key) {
				return mid;
			} else if (arr[mid] < key) {
				first = mid + 1;
			} else {
				last = mid - 1;
			}
		}
		return -1;
	}

	public static void main(String[] args) {

		int arr[] = { 10, 20, 30, 40, 50, 60, 70 };
		int key = 50;

		System.out.println(binarySearch(arr, key));

	}

}
