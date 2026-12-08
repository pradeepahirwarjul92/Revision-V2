package com.heg.linkedlist;

public class P004_FindIntersectionPointTwoLinkedLists {
	 static class Node {
	        int data;
	        Node next;

	        Node(int data) {
	            this.data = data;
	        }
	    }

	    static Node getIntersection(Node headA, Node headB) {

	        Node a = headA;
	        Node b = headB;

	        while (a != b) {

	            a = (a == null) ? headB : a.next;

	            b = (b == null) ? headA : b.next;
	        }

	        return a;
	    }

	    static void printList(Node head) {

	        while (head != null) {
	            System.out.print(head.data + " -> ");
	            head = head.next;
	        }

	        System.out.println("null");
	    }

	    public static void main(String[] args) {

	        // Common part
	        Node common = new Node(7);
	        common.next = new Node(8);
	        common.next.next = new Node(9);

	        // First list: 1 -> 2 -> 7 -> 8 -> 9
	        Node headA = new Node(1);
	        headA.next = new Node(2);
	        headA.next.next = common;

	        // Second list: 3 -> 4 -> 5 -> 7 -> 8 -> 9
	        Node headB = new Node(3);
	        headB.next = new Node(4);
	        headB.next.next = new Node(5);
	        headB.next.next.next = common;

	        System.out.println("List A:");
	        printList(headA);

	        System.out.println("List B:");
	        printList(headB);

	        Node intersection = getIntersection(headA, headB);

	        if (intersection != null) {
	            System.out.println("Intersection Node: " + intersection.data);
	        } else {
	            System.out.println("No Intersection");
	        }
	    }
}
