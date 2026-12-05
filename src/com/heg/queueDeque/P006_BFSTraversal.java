package com.heg.queueDeque;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class P006_BFSTraversal {
	 public static List<Integer> bfs(
		        int vertices,
		        ArrayList<ArrayList<Integer>> adj,
		        int start
		    ) {

		        boolean[] visited = new boolean[vertices];

		        Queue<Integer> queue = new LinkedList<>();

		        List<Integer> result = new ArrayList<>();

		        // Start BFS
		        visited[start] = true;
		        queue.offer(start);

		        while (!queue.isEmpty()) {

		            // Remove front node
		            int node = queue.poll();

		            result.add(node);

		            // Visit all neighbours
		            for (int neighbour : adj.get(node)) {

		                if (!visited[neighbour]) {

		                    visited[neighbour] = true;

		                    queue.offer(neighbour);
		                }
		            }
		        }

		        return result;
		    }

		    public static void main(String[] args) {

		        int vertices = 7;

		        ArrayList<ArrayList<Integer>> adj =
		            new ArrayList<>();

		        for (int i = 0; i < vertices; i++) {
		            adj.add(new ArrayList<>());
		        }

		        // Add undirected edges
		        addEdge(adj, 0, 1);
		        addEdge(adj, 0, 2);
		        addEdge(adj, 1, 3);
		        addEdge(adj, 1, 4);
		        addEdge(adj, 2, 5);
		        addEdge(adj, 2, 6);

		        List<Integer> ans = bfs(vertices, adj, 0);

		        System.out.println("BFS Traversal: " + ans);
		    }

		    static void addEdge(
		        ArrayList<ArrayList<Integer>> adj,
		        int u,
		        int v
		    ) {

		        adj.get(u).add(v);
		        adj.get(v).add(u);
		    }
}
