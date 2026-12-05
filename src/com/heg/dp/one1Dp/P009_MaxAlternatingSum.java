package com.heg.dp.one1Dp;

public class P009_MaxAlternatingSum {
	
	public static long maxAlternatingSum(int[] nums) {
		
		int n = nums.length;
		
		long[] even = new long[n + 1];
		long[] odd  = new long[n + 1];
		
		//Base Case 
		even[0] = 0;
		odd [0] = 0;
		
		for(int i =1 ; i <= n ; i++) {
			
			int x = nums[i - 1];
			
			//Add current element 
			even[i] = Math.max(even[i - 1], odd [i - 1 ] + x);
			
			// Substract current element 
			odd[i] = Math.max(odd[i - 1], even[ i - 1] - x); 
			
			
		}
		
		return even[n];
		
	}
	
	public static void main(String[] args) {
		int[] nums = {4, 2, 5, 3};
		System.out.println(maxAlternatingSum(nums));
	}

}
