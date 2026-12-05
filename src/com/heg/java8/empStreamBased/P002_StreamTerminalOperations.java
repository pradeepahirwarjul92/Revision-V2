package com.heg.java8.empStreamBased;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class P002_StreamTerminalOperations {
	
	public static void main(String[] args) {
		System.out.println("\nQ1. findFirst() vs findAny()");
		List<Integer> list = Arrays.asList(10, 20, 30, 40);

        Optional<Integer> first =
            list.stream().findFirst();

        Optional<Integer> any =
            list.stream().findAny();

        System.out.println(first.get());
        System.out.println(any.get());
        
        
		System.out.println("\nQ2. limit() vs skip()");
		
		 List<Integer> result1 = list.stream()
		            .limit(3)
		            .collect(Collectors.toList());

		        List<Integer> result2 = list.stream()
		            .skip(2)
		            .collect(Collectors.toList());

		        System.out.println(result1);
		        System.out.println(result2);
		        
		System.out.println("\nQ3. Convert Strings to uppercase");
		List<Integer> numbers =
	            Arrays.asList(10, 20, 30, 40, 50);
		 int sum = numbers.stream()
		            .reduce(0, (a, b) -> a + b);

		        System.out.println("Sum: " + sum);
		        
		System.out.println("\nQ4. Find maximum and minimum using Streams");
		
		  List<Integer> numbersV1 =
		            Arrays.asList(10, 50, 20, 80, 30);

		        Optional<Integer> max = numbersV1.stream()
		            .max(Comparator.naturalOrder());

		        Optional<Integer> min = numbersV1.stream()
		            .min(Comparator.naturalOrder());

		        System.out.println("Maximum: " + max.get());
		        System.out.println("Minimum: " + min.get());
		        
		        
		        Optional<Integer> maxV1 =
		        	    numbers.stream().max(Integer::compareTo);

		        	Optional<Integer> minV1 =
		        	    numbers.stream().min(Integer::compareTo);
		        	
		        	
		System.out.println("\nQ5. Stream.of() vs Arrays.stream()");
		
		Stream<Integer> stream =
	            Stream.of(10, 20, 30, 40);

	        stream.forEach(System.out::println);
	        
	        System.out.println("---------------");
	        int[] arr = {10, 20, 30, 40};

	        IntStream streamV1 = Arrays.stream(arr);

	        streamV1.forEach(System.out::println);
	}

}
