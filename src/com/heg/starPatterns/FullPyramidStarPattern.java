package com.heg.starPatterns;

public class FullPyramidStarPattern {
	
	public static void main(String[] args) {
		
		int n = 5;
		for(int i =1; i<= n ; i++) {
			
			//print spaces 
			for(int j =1; j <= n -i; j++) {
				System.out.print(" ");
			}
			
			//print stars
			for(int j =1 ; j <= (2 * i -1 ); j++) {
				System.out.print("*");
			}
			
			System.out.println();
			
			
		}
		
		System.out.println();
		
		  for (int i = n; i >= 1; i--) {

	            // Print spaces
	            for (int j = 1; j <= n - i; j++) {
	                System.out.print(" ");
	            }

	            // Print stars
	            for (int j = 1; j <= (2 * i - 1); j++) {
	                System.out.print("*");
	            }

	            System.out.println();
	        }
		
	}

}
