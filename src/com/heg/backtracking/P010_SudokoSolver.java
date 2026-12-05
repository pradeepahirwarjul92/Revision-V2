package com.heg.backtracking;

public class P010_SudokoSolver {
	
	public static boolean solveSudoko(int[][] board) {
		
		//Find the empty cell
		
		for(int row =0 ; row < 9 ; row++) {
			
			for(int col = 0 ; col < 9 ; col++) {
				
				if(board[row][col] ==0) {
					
					//try digit 1 to 9
					
					for(int num =1; num <=9 ; num ++) {
						
						if(isSafe(board,row,col,num)) {
							
							//1. chosse
							
							board[row][col] = num;
							
							// explore
							
							if(solveSudoko(board)) {
								return true;
							}
							
							
							//backtrack
							board[row][col] = 0;
						}
					}
					return false;
				}
			}
		}
		return true;
	}
	
	
	static boolean isSafe(int board[][], int row,int col, int num) {
		
		//check the row and colum
		for(int i =0; i<9; i++) {
			if( board[row][i] == num || 
				board[i][col] == num){
					return false;
				}	
		}
		
		int startRow = (row/3)*3;
		int startCol = (col/3)*3;
		
		
		for(int i = startRow ; i < startRow+3; i++) {
			for(int j =startCol; j<startCol +3; j++) {
				if(board[i][j] == num) {
					return false;
				}
			}
		}
		return true;
	}
	
	public static void printBoard(int[][] board) {
		
		for(int i =0 ; i< 9 ; i++) {
			
			for(int j =0 ; j < 9 ; j++) {
				System.out.print(board[i][j]  + " ");
			}
			
			System.out.println();
		}
		
	}
	
	
	public static void main(String[] args) {
		int[][] board = {
			    {5, 3, 0, 0, 7, 0, 0, 0, 0},
			    {6, 0, 0, 1, 9, 5, 0, 0, 0},
			    {0, 9, 8, 0, 0, 0, 0, 6, 0},
			    {8, 0, 0, 0, 6, 0, 0, 0, 3},
			    {4, 0, 0, 8, 0, 3, 0, 0, 1},
			    {7, 0, 0, 0, 2, 0, 0, 0, 6},
			    {0, 6, 0, 0, 0, 0, 2, 8, 0},
			    {0, 0, 0, 4, 1, 9, 0, 0, 5},
			    {0, 0, 0, 0, 8, 0, 0, 7, 9}
			};
		
		 if (solveSudoko(board)) {
		        System.out.println("Sudoku Solved!");
		        printBoard(board);
		    } else {
		        System.out.println("No solution exists");
		    }
		
	}

}
