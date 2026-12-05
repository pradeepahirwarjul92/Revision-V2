package com.heg.graph;

import java.util.ArrayList;

public class GraphList {
	 public static void main(String[] args) {

	        // Step 1: Number of vertices
	        int V = 4;

	        // Step 2: Create adjacency list
	        ArrayList<ArrayList<Integer>> graph =
	            new ArrayList<>();

	        // Step 3: Initialize each vertex
	        for (int i = 0; i < V; i++) {

	            graph.add(new ArrayList<>());
	        }

	        // Step 4: Add edges

	        graph.get(0).add(1);
	        graph.get(1).add(0);

	        graph.get(0).add(2);
	        graph.get(2).add(0);

	        graph.get(1).add(3);
	        graph.get(3).add(1);

	        graph.get(2).add(3);
	        graph.get(3).add(2);

	        // Step 5: Print graph

	        for (int i = 0; i < V; i++) {

	            System.out.println(
	                i + " -> " + graph.get(i)
	            );
	        }
	    }
}
