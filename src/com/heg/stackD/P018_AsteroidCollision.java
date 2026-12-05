package com.heg.stackD;

import java.util.Arrays;
import java.util.Stack;

public class P018_AsteroidCollision {
	 public static int[] asteroidCollision(int[] asteroids) {

	        Stack<Integer> stack = new Stack<>();

	        for (int asteroid : asteroids) {

	            boolean destroyed = false;

	            // Collision condition
	            while (!stack.isEmpty() &&
	                   stack.peek() > 0 &&
	                   asteroid < 0) {

	                // Previous asteroid is smaller
	                if (stack.peek() < -asteroid) {
	                    stack.pop();
	                }

	                // Both asteroids are equal
	                else if (stack.peek() == -asteroid) {
	                    stack.pop();
	                    destroyed = true;
	                    break;
	                }

	                // Previous asteroid is bigger
	                else {
	                    destroyed = true;
	                    break;
	                }
	            }

	            // Add asteroid if it survives
	            if (!destroyed) {
	                stack.push(asteroid);
	            }
	        }

	        // Convert stack to array
	        int[] result = new int[stack.size()];

	        for (int i = 0; i < stack.size(); i++) {
	            result[i] = stack.get(i);
	        }

	        return result;
	    }

	    public static void main(String[] args) {

	        int[] asteroids = {5, 10, -5};

	        int[] result = asteroidCollision(asteroids);

	        System.out.println("Final Asteroids: "
	                + Arrays.toString(result));
	    }
}
