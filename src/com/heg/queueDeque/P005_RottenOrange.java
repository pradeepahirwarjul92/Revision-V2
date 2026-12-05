package com.heg.queueDeque;

import java.util.LinkedList;
import java.util.Queue;

public class P005_RottenOrange {
	public static int orangesRotting(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();

        int fresh = 0;
        int minutes = 0;

        // Four directions: up, down, left, right
        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        // Step 1: Find rotten and fresh oranges
        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});
                } 
                else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        // No fresh oranges
        if (fresh == 0) {
            return 0;
        }

        // Step 2: Multi-source BFS
        while (!queue.isEmpty()) {

            int size = queue.size();
            boolean rottedThisMinute = false;

            // Process one level
            for (int i = 0; i < size; i++) {

                int[] current = queue.poll();

                int r = current[0];
                int c = current[1];

                // Check four directions
                for (int[] dir : directions) {

                    int nr = r + dir[0];
                    int nc = c + dir[1];

                    // Check boundaries and fresh orange
                    if (nr >= 0 && nr < rows &&
                        nc >= 0 && nc < cols &&
                        grid[nr][nc] == 1) {

                        // Make orange rotten
                        grid[nr][nc] = 2;

                        fresh--;

                        queue.offer(new int[]{nr, nc});

                        rottedThisMinute = true;
                    }
                }
            }

            // Count minute only if an orange became rotten
            if (rottedThisMinute) {
                minutes++;
            }
        }

        // Step 3: Check remaining fresh oranges
        return fresh == 0 ? minutes : -1;
    }

    public static void main(String[] args) {

        int[][] grid = {
            {2, 1, 1},
            {1, 1, 0},
            {0, 1, 1}
        };

        System.out.println(
            "Minimum minutes: " + orangesRotting(grid)
        );
    }
}
