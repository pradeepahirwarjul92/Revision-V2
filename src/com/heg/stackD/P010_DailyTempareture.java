package com.heg.stackD;

import java.util.Arrays;
import java.util.Stack;

public class P010_DailyTempareture {

	 public static int[] dailyTemperatures(int[] temperatures) {

	        int n = temperatures.length;

	        int[] answer = new int[n];

	        Stack<Integer> stack = new Stack<>();

	        for (int i = 0; i < n; i++) {

	            while (!stack.isEmpty() &&
	                   temperatures[i] > temperatures[stack.peek()]) {

	                int previousIndex = stack.pop();

	                answer[previousIndex] = i - previousIndex;
	            }

	            stack.push(i);
	        }

	        return answer;
	    }

	    public static void main(String[] args) {

	        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};

	        int[] result = dailyTemperatures(temperatures);

	        System.out.println("Input: " +
	                Arrays.toString(temperatures));

	        System.out.println("Output: " +
	                Arrays.toString(result));
	    }
}
