package com.heg.linkedlist;

public class P003_CloneLinkedListRandomPointer {

	 static class Node {
	        int data;
	        Node next;
	        Node random;

	        Node(int data) {
	            this.data = data;
	        }
	    }

	 static Node cloneList(Node head) {

	        if (head == null) {
	            return null;
	        }

	        // Step 1: Insert cloned nodes
	        Node curr = head;

	        while (curr != null) {

	            Node clone = new Node(curr.data);

	            clone.next = curr.next;
	            curr.next = clone;

	            curr = clone.next;
	        }

	        // Step 2: Set random pointers
	        curr = head;

	        while (curr != null) {

	            Node clone = curr.next;

	            if (curr.random != null) {
	                clone.random = curr.random.next;
	            }

	            curr = clone.next;
	        }

	        // Step 3: Separate lists
	        Node dummy = new Node(-1);
	        Node copyTail = dummy;

	        curr = head;

	        while (curr != null) {

	            Node clone = curr.next;

	            curr.next = clone.next;

	            copyTail.next = clone;
	            copyTail = clone;

	            curr = curr.next;
	        }

	        return dummy.next;
	    }

	    static void printList(Node head) {

	        while (head != null) {

	            System.out.print(head.data + " (Random: ");

	            if (head.random != null) {
	                System.out.print(head.random.data);
	            } else {
	                System.out.print("null");
	            }

	            System.out.println(")");

	            head = head.next;
	        }
	    }

	    public static void main(String[] args) {

	        Node n1 = new Node(10);
	        Node n2 = new Node(20);
	        Node n3 = new Node(30);

	        n1.next = n2;
	        n2.next = n3;

	        n1.random = n3;
	        n2.random = n1;
	        n3.random = n2;

	        System.out.println("Original List:");
	        printList(n1);

	        Node cloned = cloneList(n1);

	        System.out.println("\nCloned List:");
	        printList(cloned);

	        System.out.println("\nOriginal List After Cloning:");
	        printList(n1);
	    }
}
