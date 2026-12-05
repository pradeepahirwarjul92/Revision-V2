package com.heg.recursion;

public class P007_TowerOfHanoi {
	
	public static void towerOfHanoi(
			int n, 
			char source,
			char auxiliary,
			char destination) {
		
		//Base condition
		
		if(n==1) {
			System.out.println("Move disk 1 to from " +source + " to " + destination);
			return;
		}
		
		///Move n-1 disk from source to auxiliary
		towerOfHanoi(n -1, source, destination,auxiliary);
		
		// Move largest disk to destination
        System.out.println("Move disk " + n + " from "
                + source + " to " + destination);
        
     // Move n-1 disks from auxiliary to destination
        towerOfHanoi(n - 1, auxiliary, source, destination);
	}
	
	public static void main(String[] args) {
		int n =3;
		towerOfHanoi(n,'A','B','C');
	}

}
