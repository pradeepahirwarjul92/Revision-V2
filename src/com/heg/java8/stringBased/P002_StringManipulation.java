package com.heg.java8.stringBased;

import java.util.stream.IntStream;

public class P002_StringManipulation {
	
	public static void main(String[] args) {
		String str = "programming";
		
		String reversed = str.chars().mapToObj(c -> (char) c)
				.collect(StringBuilder::new, //Supplier (Creates a new, empty StringBuilder)
						StringBuilder::append, //Accumulator (Takes an element from the stream. Appends it to the existing StringBuilder)
						StringBuilder::append) //Combines two StringBuilder objects.
				.reverse()
				.toString();
		System.out.println(reversed);
		
		
		String str2 = "madam";
		
		boolean isPalinfrom = IntStream.range(0, str2.length()/2)
				.allMatch(i -> str2.charAt(i) == str2.charAt(str2.length()-1 -i));
		
		System.out.println(isPalinfrom);
		
	}

}
