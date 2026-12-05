package com.heg.graph;

public class EdgeList {
	public static void main(String[] args) {

        int[][] edges = {

            {0, 1},
            {0, 2},
            {1, 3},
            {2, 3}

        };

        for (int i = 0; i < edges.length; i++) {

            System.out.println(
                edges[i][0] + " - " + edges[i][1]
            );
        }
    }
}
