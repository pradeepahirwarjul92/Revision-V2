package com.heg.java8.functionInterface;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class P001_BasicFunctionalInterface {
	
	public static void main(String[] args) {
		
		System.out.println("\nQ1. Predicate – Input → Boolean");
		
		Predicate<Integer> p = num -> num > 10;
		System.out.println(p.test(20));
		System.out.println(p.test(5));
		
		System.out.println("\nQ2. Function – Input → Output");
		Function<Integer,Integer> f = num -> num*num;
		System.out.println(f.apply(5));
		System.out.println(f.apply(10));
		
		System.out.println("\nQ3. Consumer – Input → No Output");
		Consumer<String> c = name -> System.out.println("Hello " +name);
		c.accept("Amit");
		c.accept("Rahul");
		
		System.out.println("\nQ4. Supplier – No Input → Output");
		Supplier<String> s = () -> "Welcome to Java 8";
		System.out.println(s.get());
		
	}
	

}
