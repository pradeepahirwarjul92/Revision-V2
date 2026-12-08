package com.heg.linkedlist;


public class DoublyLinkedList {
	
	static class  Node {
	    int data;
	    Node prev;
	    Node next;

	    Node(int data) {
	        this.data = data;
	        this.prev = null;
	        this.next = null;
	    }
	}
	
	static void printForward(Node head) {

	    Node temp = head;

	    while (temp != null) {
	        System.out.print(temp.data + " <-> ");
	        temp = temp.next;
	    }

	    System.out.println("null");
	}
	
	
	static void printBackward(Node head) {

	    if (head == null) return;

	    Node temp = head;

	    // Reach last node
	    while (temp.next != null) {
	        temp = temp.next;
	    }

	    // Move backward
	    while (temp != null) {
	        System.out.print(temp.data + " <-> ");
	        temp = temp.prev;
	    }

	    System.out.println("null");
	}
	
	static Node insertAtBeginning(Node head, int value) {

	    Node newNode = new Node(value);

	    if (head == null) {
	        return newNode;
	    }

	    newNode.next = head;
	    head.prev = newNode;

	    return newNode;
	}
	
	static Node insertAtEnd(Node head, int value) {

	    Node newNode = new Node(value);

	    if (head == null) {
	        return newNode;
	    }

	    Node temp = head;

	    while (temp.next != null) {
	        temp = temp.next;
	    }

	    temp.next = newNode;
	    newNode.prev = temp;

	    return head;
	}
	
	static Node deleteFirst(Node head) {

	    if (head == null) {
	        return null;
	    }

	    if (head.next == null) {
	        return null;
	    }

	    head = head.next;
	    head.prev = null;

	    return head;
	}
	
	static Node deleteLast(Node head) {

	    if (head == null || head.next == null) {
	        return null;
	    }

	    Node temp = head;

	    while (temp.next != null) {
	        temp = temp.next;
	    }

	    temp.prev.next = null;

	    return head;
	}
	
	static Node reverseDLL(Node head) {

	    Node current = head;
	    Node temp = null;

	    while (current != null) {

	        temp = current.prev;
	        current.prev = current.next;
	        current.next = temp;

	        current = current.prev;
	    }

	    if (temp != null) {
	        head = temp.prev;
	    }

	    return head;
	}
	
	void display(Node head) {
	    if (head == null) {
	        return;
	    }

	    Node temp = head;

	    do {
	        System.out.print(temp.data + " ");
	        temp = temp.next;
	    } while (temp != head);
	}
	
	
	
	public static void main(String[] args) {
		Node first = new Node(10);
		Node second = new Node(20);
		Node third = new Node(30);
		
		first.next = second;

		second.prev = first;
		second.next = third;

		third.prev = second;
	}

}
