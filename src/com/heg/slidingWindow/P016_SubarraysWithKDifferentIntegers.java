package com.heg.slidingWindow;

import java.util.HashMap;

public class P016_SubarraysWithKDifferentIntegers {

	public static int subarraysWithKDistinct(int[] nums, int k ) {
		return atMostK(nums, k) - atMostK(nums, k-1);
	}
	
	
	//count subarrays having at most k distinct interges
	
	public static int atMostK(int[] nums, int k) {
		
		if( k < 0) {
			return 0;
		}
		
		
		HashMap<Integer,Integer> map = new HashMap();
		
		int left = 0;
		int count = 0;
		
		for(int right = 0 ; right < nums.length ; right++) {
			
			//add element to the window
			
			map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);
			
			//Maintain at most k distinct elements
			
			while(map.size() > k) {
				int element = nums[left];
				
				map.put(element, map.get(element) -1);
				if(map.get(element) ==0) {
					map.remove(element);
				}
				
				left++;
			}
			
			//cout all valid subarray ending at right
			count += right - left + 1;
			
		}
		return count;
		
	}
	
	 public static void main(String[] args) {

	        int[] nums = {1, 2, 1, 2, 3};
	        int k = 2;

	        int result = subarraysWithKDistinct(nums, k);

	        System.out.println("Number of subarrays: " + result);
	    }
}
