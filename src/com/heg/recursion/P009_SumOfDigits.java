package com.heg.recursion;

public class P009_SumOfDigits {

	public static int sumOfDigits(int n) {
		// Base condition

		if (n == 0) {
			return 0;
		}

		// Recursive call

		return (n % 10) + sumOfDigits(n / 10);
	}

	public static void main(String[] args) {
		int n = 12345;

		System.out.println("Sum of Digits :: " + sumOfDigits(n));
		
		
	}
}
