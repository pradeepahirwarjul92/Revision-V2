package com.heg.binarySearch;

public class P010_SearchInRotatedSortedArray {

	public static int search(int[] arr, int key) {
		int first = 0;
		int last = arr.length -1;
		
		while(first <= last) {
			
			int mid = first + (last-first)/2;
			
			if(arr[mid] == key) {
				return mid;
			}
			
			//Check whether left half is sorted			
			if(arr[mid]>=arr[first]) {
				//Check if key lies in left half
				
				if(key >= arr[first] && key < arr[mid]) {
					last = mid-1;
				}else {
					first = mid+1;
				}
				
			}else { // Othersise right half is sorted
				
				if(key > arr[mid] && key <= arr[last]) {
					first = mid+1;
				}else {
					last = mid -1;
				}
			}
		}
		return -1;
	}
	
	public static void main(String[] args) {

		int arr[] = { 40, 50, 60, 70, 10, 20, 30 };

		int key = 20;

		System.out.println(search(arr, key));
	}
}
