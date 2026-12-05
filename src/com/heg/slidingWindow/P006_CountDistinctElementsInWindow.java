package com.heg.slidingWindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class P006_CountDistinctElementsInWindow {

	public static List<Integer> countDistinct(int[] arr, int k){
		List<Integer> result = new ArrayList();
		
		if(arr == null || k <=0  || k > arr.length) {
			return result;
		}
		
		Map<Integer,Integer> map = new HashMap();
		
		int left =0;
		for(int right = 0 ; right <arr.length ; right++) {
			//add current element
			
			map.put(arr[right], map.getOrDefault(arr[right], 0) +1); // Check when window size becomes k
            if (right - left + 1 == k) {

                // Number of distinct elements
                result.add(map.size());

                // Remove left element
                int leftElement = arr[left];

                map.put(
                    leftElement,
                    map.get(leftElement) - 1
                );

                // Remove key if frequency becomes zero
                if (map.get(leftElement) == 0) {
                    map.remove(leftElement);
                }

                // Slide window
                left++;
            }
        }

        return result;
	}
	
	 public static void main(String[] args) {

	        int[] arr = {1, 2, 1, 3, 4, 2, 3};

	        int k = 4;

	        List<Integer> result = countDistinct(arr, k);

	        System.out.println("Distinct counts: " + result);
	    }
}
