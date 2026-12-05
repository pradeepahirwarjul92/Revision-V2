package com.heg.binarySearch;

public class P008_SquareRootUsingBinarySearch {
	
	public static int squareRoot(int n) {
		int first = 0;
		int last = n;
		int result = 0;

		while (first <= last) {
			
			int mid = first + (last - first) / 2;

			if (mid == 0 || mid <= n / mid) {
				result = mid;
				first = mid + 1;
			} else {
				last = mid - 1;
			}
		}
		return result;
	}
	
	public static void main(String[] args) {

	        int n = 30;

	        System.out.println("Square root: " + squareRoot(n));
	    }

}
