package com.heg.queueDeque;

import java.util.Stack;

public class P001_ImplementQueueUsingStack {
	 static class MyQueue {

	        Stack<Integer> stack1 = new Stack<>();
	        Stack<Integer> stack2 = new Stack<>();

	        // Insert element
	        public void push(int x) {
	            stack1.push(x);
	        }

	        // Move elements when stack2 is empty
	        private void transfer() {

	            if (stack2.isEmpty()) {

	                while (!stack1.isEmpty()) {
	                    stack2.push(stack1.pop());
	                }
	            }
	        }

	        // Remove front element
	        public int pop() {

	            transfer();

	            if (stack2.isEmpty()) {
	                throw new RuntimeException("Queue is empty");
	            }

	            return stack2.pop();
	        }

	        // Get front element
	        public int peek() {

	            transfer();

	            if (stack2.isEmpty()) {
	                throw new RuntimeException("Queue is empty");
	            }

	            return stack2.peek();
	        }

	        // Check whether queue is empty
	        public boolean empty() {
	            return stack1.isEmpty() && stack2.isEmpty();
	        }
	    }

	    public static void main(String[] args) {

	        MyQueue q = new MyQueue();

	        q.push(10);
	        q.push(20);
	        q.push(30);

	        System.out.println("Pop: " + q.pop());
	        System.out.println("Peek: " + q.peek());

	        q.push(40);

	        System.out.println("Pop: " + q.pop());
	        System.out.println("Pop: " + q.pop());
	        System.out.println("Pop: " + q.pop());

	        System.out.println("Is Empty: " + q.empty());
	    }
}
