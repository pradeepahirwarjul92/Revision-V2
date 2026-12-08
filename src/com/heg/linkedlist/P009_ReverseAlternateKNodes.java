package com.heg.linkedlist;
/*
Approach:
- Reverse first K nodes.
- Skip next K nodes.
- Repeat until the list ends.
- Leave the incomplete final group as it is.
*/
public class P009_ReverseAlternateKNodes {
	 static class Node {
	        int data;
	        Node next;

	        Node(int data) {
	            this.data = data;
	        }
	    }

	    static Node reverseAlternateK(Node head, int k) {

	        if (head == null || k <= 1) {
	            return head;
	        }

	        Node curr = head;
	        Node prev = null;
	        Node next = null;

	        int count = 0;

	        // Reverse first K nodes
	        while (curr != null && count < k) {

	            next = curr.next;
	            curr.next = prev;

	            prev = curr;
	            curr = next;

	            count++;
	        }

	        // Connect original head to next group
	        if (head != null) {
	            head.next = curr;
	        }

	        // Skip next K nodes
	        count = 0;

	        while (count < k - 1 && curr != null) {

	            curr = curr.next;
	            count++;
	        }

	        // Process remaining nodes
	        if (curr != null) {
	            curr.next = reverseAlternateK(
	                curr.next, k
	            );
	        }

	        return prev;
	    }

	    static void printList(Node head) {

	        while (head != null) {
	            System.out.print(head.data + " -> ");
	            head = head.next;
	        }

	        System.out.println("null");
	    }

	    public static void main(String[] args) {

	        Node head = new Node(1);
	        head.next = new Node(2);
	        head.next.next = new Node(3);
	        head.next.next.next = new Node(4);
	        head.next.next.next.next = new Node(5);
	        head.next.next.next.next.next = new Node(6);
	        head.next.next.next.next.next.next = new Node(7);
	        head.next.next.next.next.next.next.next = new Node(8);

	        int k = 2;

	        System.out.println("Original List:");
	        printList(head);

	        head = reverseAlternateK(head, k);

	        System.out.println("After reversing alternate groups:");
	        printList(head);
	    }
}
