package com.heg.slidingWindow;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class P009_FruitsIntoBaskets {

	public static int totalFruit(int[] fruits) {
		Map<Integer,Integer> map = new HashMap<>();
		
		int left =0;
		int maxFruits = 0;
		
		for(int right =0 ; right < fruits.length ; right++) {
			//Add current fruit
			int fruit = fruits[right];
			map.put(fruit, map.getOrDefault(fruit, 0)+1);
			
			//shrink window if more than 2 fruits types
			while(map.size() > 2) {
				int leftFruit = fruits[left];
				
				map.put(leftFruit, map.get(leftFruit) -1);
				
				//Remove fruit type ig frequncy becomes zero
				
				if(map.get(leftFruit) ==0) {
					map.remove(leftFruit);
				}
				left++;
			}
			
			//Update maximum fruits collected
			int windowLength = right - left +1;
			maxFruits = Math.max(maxFruits, windowLength);
		}
		
		return maxFruits;
	}
	
	public static int[] totalFruitV1(int[] fruits) {

        Map<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int maxFruits = 0;
        int startIndex = 0;

        for (int right = 0; right < fruits.length; right++) {

            int fruit = fruits[right];

            map.put(fruit, map.getOrDefault(fruit, 0) + 1);

            while (map.size() > 2) {

                int leftFruit = fruits[left];

                map.put(leftFruit, map.get(leftFruit) - 1);

                if (map.get(leftFruit) == 0) {
                    map.remove(leftFruit);
                }

                left++;
            }

            int windowLength = right - left + 1;

            if (windowLength > maxFruits) {
                maxFruits = windowLength;
                startIndex = left;
            }
        }

        return Arrays.copyOfRange(
            fruits, startIndex, startIndex + maxFruits
        );
    }
	
	  public static void main(String[] args) {

	        int[] fruits = {1, 2, 1, 2, 3};

	        int result = totalFruit(fruits);

	        System.out.println("Maximum fruits collected: " + result);
	        
	        
	        int[] resultV1 = totalFruitV1(fruits);

	        System.out.println("Maximum fruits: " + resultV1.length);
	        System.out.println("Fruits collected: " + Arrays.toString(resultV1));
	    }
}
