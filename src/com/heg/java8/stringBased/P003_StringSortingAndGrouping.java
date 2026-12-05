package com.heg.java8.stringBased;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class P003_StringSortingAndGrouping {
	
	public static void main(String[] args) {
		String str = "java is easy and programming is powerful";
		
		System.out.println("\nQ1. Find the longest word in a String. ");
		String longestWord = Arrays.stream(str.split("\\s+"))
				.max(Comparator.comparing(String::length))
				.orElse(null);
		System.out.println("Longest Word :: " +longestWord);
		
		
		System.out.println("\nQ2. Sort strings by length. ");
		List<String> list = Arrays.stream(str.split("\\s+"))
				.sorted(Comparator.comparing(String::length).reversed())
				.collect(Collectors.toList());
		
		list.forEach(System.out::println);
		
		
		System.out.println("\nQ3. Grouping by Lenght . ");
		
		Map<Integer, String> mapV2 = Arrays.stream(str.split("\\s+"))
		        .collect(Collectors.toMap(
		                String::length,
		                Function.identity(),
		                (a, b) -> a
		        ));
		
		System.out.println(mapV2);
		
		
	}

}
