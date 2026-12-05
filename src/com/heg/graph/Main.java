package com.heg.graph;

import java.util.ArrayList;

public class Main {
	
	static void addFriend(
			ArrayList<ArrayList<Integer>> graph, 
			int a, 
			int b) {
		graph.get(a).add(b);
		graph.get(b).add(a);
		
	}
	
	public static void main(String[] args) {
		
		//1. Create 5 empty friendship lists
		
		ArrayList<ArrayList<Integer>> graph = 
				new ArrayList<>();
		
		for(int i =0; i <5 ;i++) {
			graph.add(new ArrayList<>());
		}
		
		/*
		Person	Number
		Rahul	0
		Amit	1
		Priya	2
		Rohit	3
		Neha	4
		*/
		
		//2. Add friendships
		addFriend(graph, 0, 1);  // Rahul - Amit
		addFriend(graph, 0, 2);  // Rahul - Priya
		addFriend(graph, 1, 3);  // Amit - Rohit
	    addFriend(graph, 2, 4);  // Priya - Neha		
		
		System.out.println(graph);
		
			
		
	}

}
