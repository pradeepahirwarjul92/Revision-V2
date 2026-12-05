package com.heg.backtracking;

import java.util.ArrayList;
import java.util.List;

public class P007_WordSearch {
	
	public static boolean exist(char[][] board,String word) {
		int m = board.length;
		int n = board[0].length;
				
		boolean[][] visited = new boolean[m][n];
		
		for(int i =0; i<m ; i++) {
			for(int j =0; j <n ; j++) {
				if(solve(i,j,0,board,word,visited)) {
					return true;
				}
			}
		}
		return false;
	}
	
	
	public static boolean solve(
			int row,
			int col,
			int index,
			char[][] board,
			String word,
			boolean[][] visited) {
		
		 int m = board.length;
	     int n = board[0].length;
	     
	     //Base condition
	     if(index == word.length()) {
	    	 return true;
	     }
	     
	     //INVALID CONDITION
	     
	     if(
	    		 row < 0 || col < 0 || 
	    		 row >=m || col >=n || 
	    		 visited[row][col] || 
	    		 board[row][col] != word.charAt(index)) {
	    	 return false;
	     }
	     
	     //MARK VISITED
	     visited[row][col] = true;
	     
	     //DOWN
	     if(solve(row+1,col, index+1,board,word,visited)) {
	    	 return true;
	     }
	      
	     if(solve(row-1,col, index+1,board,word,visited)) {
	    	 return true;
	     }
	     
	  // RIGHT
	        if (solve(row, col + 1, index + 1,
	                board, word, visited)) {
	            return true;
	        }

	        // LEFT
	        if (solve(row, col - 1, index + 1,
	                board, word, visited)) {
	            return true;
	        }

	        // BACKTRACK
	        visited[row][col] = false;

	        return false;
	        
	}
	
	
	public static List<String> findPaths(char[][] board, String word) {

        List<String> paths = new ArrayList<>();

        int m = board.length;
        int n = board[0].length;

        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                solve(i, j, 0, board, word,
                      visited, "", paths);
            }
        }

        return paths;
    }

    public static void solve(
            int row, int col, int index,
            char[][] board, String word,
            boolean[][] visited,
            String path, List<String> paths) {

        int m = board.length;
        int n = board[0].length;

        // BASE CONDITION
        if (index == word.length()) {
            paths.add(path);
            return;
        }

        // INVALID CONDITION
        if (row < 0 || col < 0 ||
            row >= m || col >= n ||
            visited[row][col] ||
            board[row][col] != word.charAt(index)) {
            return;
        }

        // MARK VISITED
        visited[row][col] = true;

        // DOWN
        solve(row + 1, col, index + 1,
              board, word, visited,
              path + "D", paths);

        // UP
        solve(row - 1, col, index + 1,
              board, word, visited,
              path + "U", paths);

        // RIGHT
        solve(row, col + 1, index + 1,
              board, word, visited,
              path + "R", paths);

        // LEFT
        solve(row, col - 1, index + 1,
              board, word, visited,
              path + "L", paths);

        // BACKTRACK
        visited[row][col] = false;
    }
    
    
	public static void main(String[] args) {
		char[][] board = {
				{'A', 'B', 'C', 'E'},
	            {'S', 'F', 'C', 'S'},
	            {'A', 'D', 'E', 'E'}
		};
		
		String word = "ABCCED";
		System.out.println(findPaths(board,word));
	}

}
