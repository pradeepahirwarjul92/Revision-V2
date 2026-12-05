package com.heg.backtracking;

import java.util.Arrays;


public class P009_NQueenProblem {
	
	public static void solveNQueens(int n ) {
		char[][] board = new char[n][n];
		
		//fill the board with empty cells
		
		for(int i =0; i< n; i++) {
			
			Arrays.fill(board[i], '.');
		}
		
		solve (0,board,n);
	}
	
	
	public static void solve(int col, char[][] board, int n) {
		
		//Base case :: all queens are placed
		if(col == n) {
			printBoard(board);
			System.out.println();
			return;
		}
		
		//try every row in current colum
		
		for(int row = 0; row < n; row++) {
			if(isSafe(row,col,board,n)) {
				 board[row][col] = 'Q';  // Place queen

			        solve(col + 1, board, n); // Next column

			        board[row][col] = '.'; // Backtrack
			}
		}
		
	}
	
	static boolean isSafe(int row,int col, char[][] board,int n) {
		
		//check the same row on the left
		for(int j =0; j<col; j++) {
			if(board[row][j] == 'Q') {
				return false;
			}			
		}
		
		//CHeck upper left diagoanl
		for(int i=row-1,j =col-1;  i>=0 && j >=0; i--,j--) {
			if(board[i][j] == 'Q') {
				return false;
			}
		}
		
		//check lower left diagonal
		
		for(int i = row+1, j = col-1; i< n && j >=0 ; i++,j--) {
			if(board[i][j] == 'Q') {
				return false;
			}
		}
		return true;
	}
	
	
	public static void printBoard(char[][] board) {
		for(char[] row : board) {
			System.out.println(Arrays.toString(row));
		}
	}
	
	public static void main(String[] args) {
		int n = 4;
		solveNQueens(n);
		
	}

}
