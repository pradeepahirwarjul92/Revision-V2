package com.heg.linkedlist;
/*
Approach: Pointer manipulation
For every pair:
- Identify first and second nodes.
- Connect the previous pair to the second node.
- Point the first node to the remaining list.
- Update the previous pointer.
*/
public class P015_SwapNodesPairs {
	 static class Node {
	        int data;
	        Node next;

	        Node(int data) {
	            this.data = data;
	        }
	    }

	    static Node swapPairs(Node head) {

	        Node dummy = new Node(-1);
	        dummy.next = head;

	        Node prev = dummy;

	        while (prev.next != null &&
	               prev.next.next != null) {

	            Node first = prev.next;
	            Node second = first.next;

	            // Swap nodes
	            first.next = second.next;
	            second.next = first;

	            // Connect previous part
	            prev.next = second;

	            // Move to next pair
	            prev = first;
	        }

	        return dummy.next;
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

	        System.out.println("Original List:");
	        printList(head);

	        head = swapPairs(head);

	        System.out.println("After Pairwise Swap:");
	        printList(head);
	    }
}
