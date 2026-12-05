package com.heg.someEasy.fixedSlidingWindow;

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

public class MaximumSubarraySizeK {

	public static int maximumSumSubarrayEqualsK(int[] arr, int k) {
		int maxSum=0;
		int windowSum =0;
		
		//intial window 
		for(int i =0; i< k; i++) {
			windowSum = windowSum +arr[i];
		}
		
		maxSum = windowSum;
		
		//sliding window
		
		for(int i = k; i<arr.length ; i++) {
			windowSum = windowSum + arr[i] - arr[i-k];			
			maxSum = Math.max(maxSum, windowSum);
			
		}
		
		
		return  maxSum;
		
	}
	
	
	
	public static int[] maximumSumSubarrayEqualsKV1(int[] arr, int k) {
		int maxSum=0;
		int windowSum =0;
		int startIndex = 0;
		
		//intial window 
		for(int i =0; i< k; i++) {
			windowSum = windowSum +arr[i];
		}
		
		maxSum = windowSum;
		
		//sliding window
		
		for(int i = k; i<arr.length ; i++) {
			windowSum = windowSum + arr[i] - arr[i-k];			
			
			if(windowSum > maxSum) {
				maxSum = windowSum;
				
				startIndex = i -k +1 ;
			}
			
			
			
		}
		
		
		return  Arrays.copyOfRange(arr, startIndex, startIndex+k);
		
	}
	
	
	
	
	public static void main(String[] args) {
		int[] arr = { 2, 1, 5, 1, 3, 2 };
		int k = 3;
		
		int result = maximumSumSubarrayEqualsK(arr, k);
		System.out.println("Reesult :; " +result);
		
		int[] resultArr = maximumSumSubarrayEqualsKV1(arr, k);

		System.out.println("Maximum Subarray Sum: " + result);
		System.out.println(Arrays.toString(resultArr));
		
	}
}
