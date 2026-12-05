package com.heg.recursion;

public class P010_CountOfDigits {

	public static int countDigits(int n) {

		// Base condition
		if (n == 0) {
			return 0;
		}

		// Recursive call

		return 1 + countDigits(n / 10);

	}

	public static void main(String[] args) {
		int n = 12345;
		System.out.println("Count of Digits :: " + countDigits(n));
	}

}
