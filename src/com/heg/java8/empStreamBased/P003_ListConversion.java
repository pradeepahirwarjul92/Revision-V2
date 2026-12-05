package com.heg.java8.empStreamBased;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class P003_ListConversion {
	
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Pradeep","Ravi","Ravi","Raju","Aniket");
		
	Map<String,Integer> map =	list.stream()
		.collect(Collectors.toMap(
				Function.identity(), 
				(String::length),
				(a,b)->a,
				HashMap::new ));
	
	System.out.println(map);
		
	}

}
