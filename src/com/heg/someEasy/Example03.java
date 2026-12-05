package com.heg.someEasy;

import java.util.Arrays;

public class Example03 {

	public static int[] reverseArray(int[] arr) {
		
		int left = 0;
		int right = arr.length -1;
		
		while(left<right) {
			int temp =arr[left];
			arr[left]=arr[right];
			arr[right]=temp;
			left++;
			right--;
		}
		
		return  arr;
		
	}
	
	public static boolean isPalindrom(int[] arr) {
		if(arr.length<0) {
			return false;
		}
		
		int left =0;
		int right = arr.length - 1;
		
		while(left < right) {
			if(arr[left] !=arr[right]) {
				return false;
			}
			left++;
			right --;
		}
		return true;
	}
	
	
	
	public static int[] twoSum(int [] arr,int target) {
		
		int left=0;
		int right = arr.length - 1;
		
		while(left<right) {
			int sum = arr[left] +arr[right];
			
			if(sum == target) {
				return new int[] {left,right};
			}else if(sum < target) {
				left++;
			}else {
				right --;
			}
			
		}
		return new int[] {-1,-1};
		
	}
	
	
	
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5 };
		
		int[] arr2 = {1,2,2,1, 1};
		
		int[] arr3 = {2,3,5,7};
		int target = 8;

		System.out.println(Arrays.toString(reverseArray(arr)));
		
		System.out.println(isPalindrom(arr2));
		
		System.out.println(Arrays.toString( twoSum(arr3,target)));
		
	}

}
