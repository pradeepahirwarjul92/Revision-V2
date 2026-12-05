package com.heg.java8.empStreamBased;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class P005_EmployeeSalaryOperations {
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
	          
	          
	      
	      System.out.println("\nQ1. Highest-paid employee.");
	      Employee highestSalry = employees.stream()
	    		  .max(Comparator.comparing(Employee::getSalary)).orElse(null);
	      System.out.println(highestSalry.getName() + " - " +highestSalry.getSalary());
	      
	      
	      System.out.println("\nQ2. Second-highest salary.");
	     Employee secondHighest = employees.stream()
	    		 .sorted(Comparator.comparing(Employee::getSalary).reversed())
	    		 .skip(1).findFirst()
	    		 .orElse(null);
	     System.out.println(secondHighest.getName() + " - " +secondHighest.getSalary());
	     
	     
	     System.out.println("\nQ3. Highest salary in each department.");
	   Map<String, Optional<Employee>>  map1 = employees.stream()
			   .collect(Collectors.groupingBy(
					   Employee::getDepartment,
					   Collectors.maxBy(
							   Comparator.comparingDouble(Employee::getSalary)
							   )
					   ));
	   map1.forEach((k,v) -> {
		   System.out.println(k +" : " +v.get().getName());
	   });
	     
	     System.out.println("\nQ4. Employees earning more than 50,000.");
	     List<String> names = employees.stream()
	    		    .filter(e -> e.getSalary() > 50000)
	    		    .map(Employee::getName)
	    		    .collect(Collectors.toList());

	    		System.out.println(names);
	     
	     System.out.println("\nQ5. Partition employees based on salary.");
	     Map<Boolean, List<Employee>> result =
	    		    employees.stream()
	    		        .collect(Collectors.partitioningBy(
	    		            e -> e.getSalary() >= 50000
	    		        ));

	    		System.out.println("Salary >= 50000:");

	    		result.get(true).forEach(System.out::println);

	    		System.out.println("Salary < 50000:");

	    		result.get(false).forEach(System.out::println);
	   
	     
	    		System.out.println("\nQ6. Average salary department-wise.");
	    	Map<String,Double> result1 =	employees.stream()
	    			.collect(Collectors.groupingBy(
	    					Employee::getDepartment,
	    					Collectors.averagingDouble(
	    							Employee::getSalary)));
	    		System.out.println(result1);
	    		
	    		
	    		System.out.println("\nQ7. Sort employees by salary and name.");
	    	List<Employee> list = 	employees.stream()
	    			.sorted(
	    					Comparator.comparingDouble(Employee::getSalary)
	    					.thenComparing(Employee::getName))
	    			.collect(Collectors.toList());
	    	
	    	list.forEach(e -> System.out.println(e.getName() + " : " +e.getSalary()));
	    	
	     
	     
	      
	}

}
