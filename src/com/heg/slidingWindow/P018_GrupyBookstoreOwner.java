package com.heg.slidingWindow;

public class P018_GrupyBookstoreOwner {
	
	public static int maxSatisfied(int[] customers, 
			int[] grumpy, 
			int minutes) {
		
		int n = customers.length;
		
		//customer already satisfied
		int satisfied = 0;
		
		//Extra customers we can satisfy using the technique
		int extra = 0; 
		
		//calculate initially satisfied customers 
		for(int i =0 ; i< n ; i++) {
			
			if(grumpy[i] == 0) {
				satisfied += customers[i];
			}			
		}
		
		//calculate extra customers in the first window
		for(int i = 0 ; i < minutes ; i++) {
			
			if(grumpy[i] == 1) {
				extra += customers[i];
			}
			
		}
		
		int maxExtra = extra;
		
		//sliding window 
		for(int i = minutes; i<n ; i++) {
			
			//Add new elements
			if(grumpy[i] == 1) {
				extra += customers[i];
			}
			
			//Remove outgoing element
			if(grumpy[i - minutes] ==1) {
				extra -= customers[i - minutes];
			}
			maxExtra = Math.max(maxExtra, extra);
		}
		
		return satisfied + maxExtra;
	}

	



	public static void main(String[] args) {

		int[] customers = { 1, 0, 1, 2, 1, 1, 7, 5 };

		int[] grumpy = { 0, 1, 0, 1, 0, 1, 0, 1 };

		int minutes = 3;

		int result = maxSatisfied(customers, grumpy, minutes);

		System.out.println("Maximum Satisfied Customers: " + result);
	}
}
