package com.heg.java8.arrayBased;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class P001_SortingAndFindingNumbers {
	
	public static void main(String[] args) {
		
		int[] arr = {10, 5, 20, 8, 30, 20, 5, 40};
		
		System.out.println("\nQ1. Find the second-highest number");
		int secondHighest = Arrays.stream(arr)
				.distinct()
				.boxed()
				.sorted(Comparator.reverseOrder())
				.skip(1)
				.findFirst()
				.orElse(null);
		System.out.println(secondHighest);
		
		
		System.out.println("\nQ2. Find the second-lowest number");
		int secondLowest = Arrays.stream(arr)
				.distinct()
				.boxed()
				.sorted()
				.skip(1)
				.findFirst()
				.orElse(null);
		System.out.println(secondLowest);
		
		System.out.println("\nQ3. Find maximum and minimum numbers");
		
		int max = Arrays.stream(arr)
		        .max()
		        .orElseThrow();

		int min = Arrays.stream(arr)
		        .min()
		        .orElseThrow();

		System.out.println("Maximum: " + max);
		System.out.println("Minimum: " + min);
		
		
		System.out.println("\nQ4. Sort an array using Java 8 Streams");
		int[] sortedArr = Arrays.stream(arr)
		        .boxed()
		        .sorted(Comparator.reverseOrder())
		        .mapToInt(Integer::intValue)
		        .toArray();

		System.out.println(Arrays.toString(sortedArr));
		
		System.out.println("\nQ5. Find the top 3 highest numbers");
		
		List<Integer> top3 = Arrays.stream(arr)
		        .distinct()
		        .boxed()
		        .sorted(Comparator.reverseOrder())
		        .limit(3)
		        .collect(Collectors.toList());

		System.out.println(top3);
		
		
		System.out.println("\nQ6. Find the third-highest number");
		Integer thirdHighest = Arrays.stream(arr)
		        .distinct()
		        .boxed()
		        .sorted(Comparator.reverseOrder())
		        .skip(2)
		        .findFirst()
		        .orElse(null);

		System.out.println(thirdHighest);
		
	}

}
