package com.heg.stackD;

import java.util.Stack;

class MinStack {

    Stack<Integer> stack;
    Stack<Integer> minStack;

    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    // Push element
    public void push(int val) {
        stack.push(val);

        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        }
    }

    // Pop element
    public void pop() {
        if (stack.isEmpty()) {
            return;
        }

        int removed = stack.pop();

        if (removed == minStack.peek()) {
            minStack.pop();
        }
    }

    // Get top element
    public int top() {
        return stack.peek();
    }

    // Get minimum element
    public int getMin() {
        return minStack.peek();
    }
}


public class P002_MinStack {

	
	 public static void main(String[] args) {

	        MinStack st = new MinStack();

	        st.push(-2);
	        st.push(0);
	        st.push(-3);

	        System.out.println("Minimum: " + st.getMin());

	        st.pop();

	        System.out.println("Top: " + st.top());

	        System.out.println("Minimum: " + st.getMin());
	    }
}
