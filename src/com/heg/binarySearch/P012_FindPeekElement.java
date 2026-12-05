package com.heg.binarySearch;

public class P012_FindPeekElement {
	
	public static int findPeakElement(int arr[] ) {
		
		int first = 0 ;
		int last =arr.length - 1;
		
		while(first<last) {
			
			int mid = first + (last-first)/2;
			
			if(arr[mid] < arr[mid+1]) {
				first = mid+1;
			}else {
				last = mid;
			}
			
		}
		return first;
	}

	 public static void main(String[] args) {

	        int arr[] = {10, 20, 30, 40, 20, 15, 5};

	        int result = findPeakElement(arr);

	        System.out.println("Peak element: " + arr[result]);
	        System.out.println("Peak index: " + result);
	    }
}
