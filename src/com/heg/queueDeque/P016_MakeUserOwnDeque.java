package com.heg.queueDeque;



class MyQueue{
	
	int arr[] = new int[100];
	int front = -1;
	int rear =  -1;
	
	
	//Insert element
	
	void enqueue(int x) {

		if (rear == 99) {
			System.out.println("Queue Overflow");
			return;
		}

		if (front == -1)
			front = 0;
		arr[++rear] = x;
		System.out.println(x + " inserted");
	}
	
	void dequeue() {
		if(front == -1) {
			System.out.println("Queue underflow");
			return;
		}
		
		System.out.println(arr[front] + " deleted");
		front++;
		if(front > rear) {
			front = rear = -1;
		}
	}
	
	
	//Display elements
	void display() {
		if(front == -1) {
			System.out.println("Queue is empty");
			return;
		}
		
		for(int i = front; i <= rear; i++) {
			System.out.println(arr[i] + " ");
		}
		System.out.println();
	}
	
}
public class P016_MakeUserOwnDeque {
	 public static void main(String args[]) {
	        MyQueue q = new MyQueue();

	        q.enqueue(10);
	        q.enqueue(20);
	        q.enqueue(30);

	        System.out.print("Queue: ");
	        q.display();

	        q.dequeue();

	        System.out.print("After deletion: ");
	        q.display();
	    }
}
