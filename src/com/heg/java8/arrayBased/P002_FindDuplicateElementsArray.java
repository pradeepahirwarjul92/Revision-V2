package com.heg.java8.arrayBased;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class P002_FindDuplicateElementsArray {
	public static void main(String[] args) {
		
		int[] arr = {10, 20, 30, 10, 40, 20, 50, 30, 60};
		
		System.out.println("\nQ1. Find duplicate elements in an array");
Set<Integer> set = new HashSet();
		
		Arrays.stream(arr)
		.filter(n -> !set.add(n)).distinct()
		.forEach(System.out::println);		
	
		
		System.out.println("\nQ2. Find unique elements in an array");
		Arrays.stream(arr)
        .boxed()
        .collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
        ))
        .entrySet()
        .stream()
        .filter(e -> e.getValue() == 1)
        .forEach(e ->
                System.out.println(e.getKey())
        );
		
		
		
		System.out.println("\nQ3. Find frequency of each number");
		Map<Integer, Long> frequencyMap = Arrays.stream(arr)
		        .boxed()
		        .collect(Collectors.groupingBy(
		                Function.identity(),
		                LinkedHashMap::new,
		                Collectors.counting()
		        ));

		System.out.println(frequencyMap);
		
		
		
		

	}

}
