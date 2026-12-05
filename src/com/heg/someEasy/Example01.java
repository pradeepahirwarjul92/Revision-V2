package com.heg.someEasy;

public class Example01 {
	public static void main(String[] args) {
		int[] arr = { 2, 4, 6, 8, 10 };

		// Access element
		// System.out.println(arr[1]);

		System.out.println(arr.length); // 5
		System.out.println();
		// Travers array

		System.out.println(arr.length);
		for (int i = 0; i < arr.length; i++) {
			System.out.println(i + " -> " + arr[i]);

		}
	}

}
