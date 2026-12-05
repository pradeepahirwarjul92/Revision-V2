package com.heg.recursion;

public class P008_JosephusProblem {
	
	public static int josephus(int n,int k) {
		
		//Base condition 
		if(n == 1) {
			return 0;
		}
		
		
		//Recursive formula
		
		return (josephus(n-1, k) + k)%n;
	}
	
	public static void main(String[] args) {
		int n = 5;
		int k = 2;
		
		int result = josephus(n,k);
		
		System.out.println("Safe position :: " +(result+1));
	}

}
