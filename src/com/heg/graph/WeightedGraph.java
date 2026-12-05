package com.heg.graph;

import java.util.ArrayList;

public class WeightedGraph {
	
	static class Pair{
		
		int node;
		int weight;
		public Pair(int node, int weight) {
			super();
			this.node = node;
			this.weight = weight;
		}
		
	}
	
	public static void main(String[] args) {
		int V =3;
		ArrayList<ArrayList<Pair>> graph = 
				new ArrayList<>();
		
		for(int i =0; i< V ; i++) {
			graph.add(new ArrayList<>());
		}
		
		
		//Add weighted undirected edge
		graph.get(0).add(new Pair(1,5));
		graph.get(1).add(new Pair(0, 5));

        graph.get(1).add(new Pair(2, 3));
        graph.get(2).add(new Pair(1, 3));

        graph.get(0).add(new Pair(2, 10));
        graph.get(2).add(new Pair(0, 10));
        
        // Print graph

        for (int i = 0; i < V; i++) {

            System.out.print(i + " -> ");

            for (Pair p : graph.get(i)) {

                System.out.print(
                    "(" + p.node + ", " + p.weight + ") "
                );
            }

            System.out.println();
        }
        
	}

}
