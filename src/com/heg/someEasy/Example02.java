package com.heg.someEasy;

public class Example02 {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3 };
		for (int i = 0; i < arr.length; i++) { //starting index
			
			for (int j = i; j < arr.length; j++) { //Selects the ending index
				
				for (int k = i; k <= j; k++) { //Prints elements between i and j
					System.out.print(arr[k] + " ");
				}
				System.out.println();
			}
		}
	}
}
