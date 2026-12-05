package com.heg.recursion;

public class P006_BinarySearchRecursively {
	
	public static int binarySearch(int[] arr, int key, int low , int high) {
		
		//Base condition 
		if(low>high) {
			return -1;
		}
		
		//Find middle index
		int mid = low+(high-low)/2;
		
		//Element found
		
		if(arr[mid] == key) {
			return mid;
			
		}
		
		if(arr[mid]<key) {
			return binarySearch(arr, key, low +1, high);
		}
		
	return binarySearch(arr, key, low, high-1);
	}
	
	public static void main(String[] args) {
		
		 int arr[] = {10, 20, 30, 40, 50, 60, 70};
		 int key = 50;
		 
		 int result = binarySearch(arr,key,0,arr.length -1);
		 
		 if(result == -1)
			 System.out.println("Element not found");
		 else
			 System.out.println("Element found at index : " +result);
	}

}
