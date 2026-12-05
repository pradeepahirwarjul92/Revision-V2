package com.heg.stackD;

import java.util.LinkedList;
import java.util.Queue;

class MyStack {

    Queue<Integer> q;

    public MyStack() {
        q = new LinkedList<>();
    }

    // Push element
    public void push(int x) {

        q.add(x);

        int size = q.size();

        // Move previous elements behind the new element
        for (int i = 0; i < size - 1; i++) {
            q.add(q.remove());
        }
    }

    // Pop element
    public int pop() {
        return q.remove();
    }

    // Get top element
    public int top() {
        return q.peek();
    }

    // Check if stack is empty
    public boolean empty() {
        return q.isEmpty();
    }
}
public class P006_ImplementStackUsingQueue {

	  public static void main(String[] args) {

	        MyStack st = new MyStack();

	        st.push(10);
	        st.push(20);
	        st.push(30);

	        System.out.println("Top: " + st.top());

	        System.out.println("Pop: " + st.pop());

	        System.out.println("Top: " + st.top());

	        System.out.println("Is Empty: " + st.empty());
	    }
}
