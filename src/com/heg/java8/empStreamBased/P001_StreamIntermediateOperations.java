package com.heg.java8.empStreamBased;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class P001_StreamIntermediateOperations {

	public static void main(String[] args) {

		System.out.println("\nQ1. Difference between map() and flatMap()");
		
		List<String> names = Arrays.asList(
		        "java", "spring", "hibernate"
		);

		List<String> result = names.stream()
		        .map(String::toUpperCase)
		        .collect(Collectors.toList());

		System.out.println(result);
		
		
		List<List<Integer>> numbers = Arrays.asList(
		        Arrays.asList(1, 2, 3),
		        Arrays.asList(4, 5, 6),
		        Arrays.asList(7, 8, 9)
		);

		List<Integer> resultV2 = numbers.stream()
		        .flatMap(List::stream)
		        .collect(Collectors.toList());

		System.out.println(resultV2);
		
		System.out.println("\nQ2. Difference between filter() and map()");
		List<Integer> numbersV3 = Arrays.asList(10, 15, 20, 25, 30);

		List<Integer> resultV3 = numbersV3.stream()
		        .filter(n -> n > 20)
		        .collect(Collectors.toList());

		System.out.println(resultV3);
		
		List<Integer> resultV3_1 = numbersV3.stream()
		        .map(n -> n * 2)
		        .collect(Collectors.toList());

		System.out.println(resultV3_1);
		
		
		System.out.println("\nQ3. Remove duplicates using distinct()");
		List<Integer> numbersV4 = Arrays.asList(
		        10, 20, 10, 30, 20, 40, 50, 30
		);
		List<Integer> resultV4 = numbersV4.stream()
		        .distinct()
		        .collect(Collectors.toList());

		System.out.println(resultV4);
		
		System.out.println("\nQ4. Sort ascending and descending");
		
		List<Integer> ascending = numbersV4.stream()
		        .sorted()
		        .collect(Collectors.toList());

		System.out.println(ascending);
		
		List<Integer> descending = numbersV4.stream()
		        .sorted(Comparator.reverseOrder())
		        .collect(Collectors.toList());

		System.out.println(descending);
		
		System.out.println("\nQ5. Convert Strings to uppercase");
		List<String> namesV5 = Arrays.asList(
		        "java", "spring", "hibernate", "microservices"
		);
       
		List<String> resultV5 = namesV5.stream()
		        .map(String::toUpperCase)
		        .collect(Collectors.toList());

		System.out.println(resultV5);
	}
}
