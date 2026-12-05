package com.heg.graph;

public class GraphMatrix {
	public static void main(String[] args) {

        // Step 1: Number of vertices
        int V = 4;

        // Step 2: Create a 2D array
        int[][] graph = new int[V][V];

        // Step 3: Add edges

        graph[0][1] = 1;
        graph[1][0] = 1;

        graph[0][2] = 1;
        graph[2][0] = 1;

        graph[1][3] = 1;
        graph[3][1] = 1;

        graph[2][3] = 1;
        graph[3][2] = 1;

        // Step 4: Print the matrix
        for (int i = 0; i < V; i++) {

            for (int j = 0; j < V; j++) {

                System.out.print(graph[i][j] + " ");
            }

            System.out.println();
        }
    }
}
