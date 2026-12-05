package com.heg.java8.empStreamBased;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class P004_GroupingAndCounting {

	public static void main(String[] args) {

		List<Employee> employees = Arrays.asList(

				new Employee(1, "Rahul", 25, 30000, "IT", "73000,73000,75000,75000,75000,75000"),
				new Employee(2, "Amit", 32, 60000, "HR", "80000,85000,80000,85000,83500,80000"),
				new Employee(3, "Priya", 28, 80000, "IT", "34000,36000,36000,39000,39000,34000"),
				new Employee(4, "Neha", 35, 120000, "Finance", "70000,73000,71500,70000,71500,73000"),
				new Employee(5, "Rohit", 29, 50000, "IT", "50000,52000,53500,52000,52000,52000"),
				new Employee(6, "Sneha", 40, 150000, "Finance", "48000,46000,46000,49500,46000,48000"),
				new Employee(7, "Vikas", 31, 70000, "HR", "60000,57000,55000,58500,60000,55000"),
				new Employee(8, "Anjali", 26, 45000, "IT", "57000,62000,59000,62000,59000,62000"),
				new Employee(9, "Karan", 38, 90000, "Finance", "45000,45000,47000,47000,45000,47000"),
				new Employee(10, "Amit", 30, 55000, "HR", "42500,41000,42500,41000,41000,41000"));

		System.out.println("\nQ1. Group employees by department.");
		Map<String, List<Employee>> map1 = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
		System.out.println(map1);

		System.out.println("\nQ2. Count employees in each department.");
		Map<String, Long> map2 = employees.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
		System.out.println(map2);
	}
}
