package com.heg.queueDeque;

class MyDeque{
	
	int arr[] = new int[100];
	int front = -1, rear = -1;
	int size = 100;
	
	boolean isFull() {
		return (front == 0 && rear == size-1) || (front == rear +1);
	}
	
	
	boolean isEmpty() {
		return front == -1;
	}
	
	
	//Insert at front 
	
	void insertFront(int x) {
		
		if(isFull()) {
			System.out.println("Deque Overflow");
			return;
		}
		
		if(isEmpty()) {
			front = rear = 0;
		}else if(front == 0) {
			front = size -1;
		}else {
			front --;
		}
		
		arr[front] =x;
		
	}
	
	void insertRear(int x) {
		
		if(isFull()) {
			System.out.println("Deque Overflow");
			return;
		}
		
		if(isEmpty()) {
			front = rear = 0;
		}else {
			rear = (rear + 1)%size;
		}
		arr[rear] = x;
	}
	
	//Delete from front
	
	void deleteFront() {
		
		if(isEmpty()) {
			System.out.println("Deque underflow");
			return;
		}
		
		System.out.println(arr[front] + " deleted");
		
		if(front == rear) {
			front = rear = -1;
		}else {
			front = (front +1)%size;
		}
		
	}
	
	
	void deleteRear() {
		if(isEmpty()) {
			System.out.println("Deque Underflow");
			return;
		}
		
		System.out.println(arr[rear] + " deleted");
		
		if(front == rear) {
			front = rear = -1;
		}else if(rear == 0) {
			rear = size -1;
		}else {
			rear --;
		}
	}
	
	void display() {
		if(isEmpty()) {
			System.out.println("Deque is empty");
			return;
		}
		
		int i = front;
		
		while(true) {
			
			System.out.print(arr[i] + " ");
			
			if(i == rear)
				break;
			i = (i+1)%size;
		}
		System.out.println();
	}
	
}
public class P010_ImplementQueueUsingArray {
	public static void main(String args[]) {
		MyDeque d = new MyDeque();

		d.insertRear(10);
		d.insertRear(20);
		d.insertFront(5);

		System.out.print("Deque: ");
		d.display();

		d.deleteFront();

		System.out.print("After deleting front: ");
		d.display();

		d.deleteRear();

		System.out.print("After deleting rear: ");
		d.display();
	}
}
