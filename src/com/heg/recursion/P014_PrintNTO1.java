package com.heg.recursion;

public class P014_PrintNTO1 {
	
	public static void printNTo1(int n) {
		if(n<=0) {
			return;
		}
		
		System.out.print(n +" ");
		
		printNTo1(n-1);
	}
	
	public static void main(String[] args) {
		int n = 10;
		printNTo1(10);
	}

}
