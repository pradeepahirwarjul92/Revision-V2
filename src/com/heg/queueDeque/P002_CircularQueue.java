package com.heg.queueDeque;

public class P002_CircularQueue {
	 static class CircularQueue {

	        int[] arr;
	        int front, rear, size, capacity;

	        CircularQueue(int capacity) {
	            this.capacity = capacity;
	            arr = new int[capacity];

	            front = -1;
	            rear = -1;
	            size = 0;
	        }

	        // Check if queue is empty
	        boolean isEmpty() {
	            return size == 0;
	        }

	        // Check if queue is full
	        boolean isFull() {
	            return size == capacity;
	        }

	        // Insert element
	        void enqueue(int value) {

	            if (isFull()) {
	                System.out.println("Queue is Full!");
	                return;
	            }

	            if (isEmpty()) {
	                front = 0;
	            }

	            rear = (rear + 1) % capacity;

	            arr[rear] = value;
	            size++;

	            System.out.println(value + " inserted");
	        }

	        // Remove element
	        int dequeue() {

	            if (isEmpty()) {
	                System.out.println("Queue is Empty!");
	                return -1;
	            }

	            int removed = arr[front];

	            if (size == 1) {
	                front = -1;
	                rear = -1;
	            } else {
	                front = (front + 1) % capacity;
	            }

	            size--;

	            return removed;
	        }

	        // Get front element
	        int peek() {

	            if (isEmpty()) {
	                System.out.println("Queue is Empty!");
	                return -1;
	            }

	            return arr[front];
	        }

	        // Display queue
	        void display() {

	            if (isEmpty()) {
	                System.out.println("Queue is Empty!");
	                return;
	            }

	            System.out.print("Queue: ");

	            for (int i = 0; i < size; i++) {

	                int index = (front + i) % capacity;

	                System.out.print(arr[index] + " ");
	            }

	            System.out.println();
	        }
	    }

	    public static void main(String[] args) {

	        CircularQueue q = new CircularQueue(5);

	        q.enqueue(10);
	        q.enqueue(20);
	        q.enqueue(30);
	        q.enqueue(40);
	        q.enqueue(50);

	        q.display();

	        System.out.println("Removed: " + q.dequeue());
	        System.out.println("Removed: " + q.dequeue());

	        q.enqueue(60);
	        q.enqueue(70);

	        q.display();

	        System.out.println("Front element: " + q.peek());
	    }
}
