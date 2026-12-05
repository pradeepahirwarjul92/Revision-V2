package com.heg.recursion;

public class P005_PowerFunction {
	
	public static int power(int base, int exponent) {
		
		//Base condition
		
		if(exponent==0) {
			return 1;
		}
		
		//Recursive call
		
		return base * power(base,exponent-1);
		
	}
	
	public static void main(String[] args) {
		int base = 2;
		int exponent = 5;
		
		System.out.println("Power :: " +power(base,exponent));
	}

}
