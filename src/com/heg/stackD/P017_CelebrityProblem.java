package com.heg.stackD;

import java.util.Stack;

public class P017_CelebrityProblem {
	 public static int celebrity(int[][] M, int n) {

	        Stack<Integer> stack = new Stack<>();

	        // Push all people
	        for (int i = 0; i < n; i++) {
	            stack.push(i);
	        }

	        // Find potential celebrity
	        while (stack.size() > 1) {

	            int a = stack.pop();
	            int b = stack.pop();

	            if (M[a][b] == 1) {
	                // a knows b, so a cannot be celebrity
	                stack.push(b);
	            } else {
	                // a does not know b, so b cannot be celebrity
	                stack.push(a);
	            }
	        }

	        // Possible celebrity
	        int candidate = stack.pop();

	        // Verify candidate
	        for (int i = 0; i < n; i++) {

	            if (i != candidate) {

	                // Celebrity should know nobody
	                // Everyone should know celebrity
	                if (M[candidate][i] == 1 ||
	                    M[i][candidate] == 0) {

	                    return -1;
	                }
	            }
	        }

	        return candidate;
	    }

	    public static void main(String[] args) {

	        int[][] M = {
	            {0, 1, 0},
	            {0, 0, 0},
	            {0, 1, 0}
	        };

	        int n = M.length;

	        int result = celebrity(M, n);

	        if (result == -1) {
	            System.out.println("No Celebrity");
	        } else {
	            System.out.println("Celebrity is: " + result);
	        }
	    }
}
