package com.heg.recursion;

public class P004_ReverseArray {

	public static void reverseArray(int arr[], int start, int end) {
		if(start>=end) {
			return ;
		}
		
		int temp =arr[start];
		arr[start]= arr[end];
		arr[end]=temp;
		
		reverseArray(arr, start +1, end-1);
	}
	
	public static void main(String[] args) {
		int arr[] = {10, 20, 30, 40, 50};

        System.out.println("Original Array:");

        for (int x : arr) {
            System.out.print(x + " ");
        }
        
        reverseArray(arr,0,arr.length-1);
        
        System.out.println("\nReversed Array:");

        for (int x : arr) {
            System.out.print(x + " ");
        }
	}
}
