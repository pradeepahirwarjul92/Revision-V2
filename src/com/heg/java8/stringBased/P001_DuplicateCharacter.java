package com.heg.java8.stringBased;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class P001_DuplicateCharacter {

	public static void main(String[] args) {
		String s = "pradeeeppp";
		
		System.out.println("\nQ1. Count occurrence of each character.");
		Map<Character,Long> map = s.chars()
				.mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(
						Function.identity(), 
						LinkedHashMap::new,
						Collectors.counting())
						);
		
		map.forEach((k,v) ->{
			System.out.println(k +" - " +v);
		});
				

		System.out.println("\nQ2. Find duplicate characters.");
		
		//P- find duplicate character 
		
		map.entrySet().stream()
		.filter(e -> e.getValue()>1)
		.forEach( e -> {
			System.out.println(e.getKey() +" - " +e.getValue());
		} );
		
		
		System.out.println("\nQ3. Find first non-repeated character.");
	Character firstNonRepeatingCHaracter=	map.entrySet().stream()
		.filter(e -> e.getValue()==1).map(Map.Entry::getKey)
		.findFirst()
		.orElse(null);
		
	System.out.println(firstNonRepeatingCHaracter);
		
	
	System.out.println("\nQ4. Find second non-repeated character.");
	Character secondNonRepeatingCHaracter=	map.entrySet().stream()
			.filter(e -> e.getValue()==1).map(Map.Entry::getKey)
			.skip(1)
			.findFirst()
			.orElse(null);
	
	System.out.println(secondNonRepeatingCHaracter);
	
	
	System.out.println("\nQ5. Find maximum occurring character.");
	Map.Entry<Character, Long> maxCountMap = 
			map.entrySet().stream()
			.max(Map.Entry.comparingByValue())
			.orElse(null);	
	System.out.println(maxCountMap);
	
	
	System.out.println("\nQ6. Count occurrence of each word.");
	String str2 = "java is easy and java is powerful";
	
	Map<String,Long> duplicateWord = Arrays.stream(str2.split("\\s+"))
			.collect(Collectors.groupingBy(
					Function.identity(),
					LinkedHashMap::new,
					Collectors.counting())
					);
	
	System.out.println(duplicateWord);
	
	
	System.out.println("\nQ7. Sorted in descending order.");

	duplicateWord.entrySet().stream()
	.sorted(Map.Entry.<String,Long>comparingByValue().reversed())
	.forEach(e -> System.out.println(
            e.getKey() + " - " + e.getValue()
    ));
	
	System.out.println("\nQ8. Sorted in descending order.");
	
Map<String,Long> sortedMapV2 =	duplicateWord.entrySet().stream()
	.sorted(Map.Entry.<String,Long>comparingByValue().reversed())
	.collect(Collectors.toMap(
			Map.Entry::getKey, 
			Map.Entry::getValue,
			(a,b) -> a,
			LinkedHashMap::new));

sortedMapV2.forEach((k,v) -> {
	System.out.println(k + " : " +v);
});
	
	
	
	
	
	
	
		
	}

}
