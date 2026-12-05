package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P008_RateInMazeProblem {

	public static List<String> findPaths(int[][] maze) {

		List<String> paths = new ArrayList();
		int n = maze.length;

		if (n == 0 || maze[0][0] == 0 || maze[n - 1][n - 1] == 0) {
			return paths;
		}

		boolean[][] visited = new boolean[n][n];

		solve(0, 0, maze, visited, "", paths);

		return paths;

	}

	public static void solve(int row, int col, int[][] maze, boolean[][] visited, String path, List<String> paths) {

		int n = maze.length;

		if (row == n - 1 && col == n - 1) {
			paths.add(path);
			return;
		}

		visited[row][col] = true;

		// DOWN
		if (row + 1 < n && maze[row + 1][col] == 1 && !visited[row + 1][col]) {
			solve(row + 1, col, maze, visited, path + "D", paths);
		}

		// UP
		if (row - 1 >= 0 && maze[row - 1][col] == 1 && !visited[row - 1][col]) {
			solve(row - 1, col, maze, visited, path + "U", paths);
		}

		// RIGHT
		if (col + 1 < n && maze[row][col+1] == 1 && !visited[row][col+1]) {
			solve(row, col+1, maze, visited, path + "R", paths);
		}

		// LEFT
		if (col - 1 >= 0 && maze[row][col-1] == 1 && !visited[row][col-1]) {
			solve(row, col -1, maze, visited, path + "L", paths);
		}
		
		//BAKCTRACK
		visited[row][col] = false;

	}

	public static void main(String[] args) {
		int[][] maze = { 
				{ 1, 0, 0, 0 },
				{ 1, 1, 0, 1 }, 
				{ 1, 1, 0, 0 }, 
				{ 0, 1, 1, 1 } 
				};

		System.out.println(findPaths(maze));
	}

}
