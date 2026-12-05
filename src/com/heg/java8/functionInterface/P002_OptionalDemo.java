package com.heg.java8.functionInterface;

import java.util.Optional;

public class P002_OptionalDemo {
	public static void main(String[] args) {
		
		String name = null;
		//System.out.println(name.length());
		
		Optional<String> name1 =  Optional.ofNullable(null);
		System.out.println(name1.isPresent());
		
		
		Optional<String> name2 = Optional.empty();
		String result2 = name2.orElse("Default");
		System.out.println(result2);
	}

}
