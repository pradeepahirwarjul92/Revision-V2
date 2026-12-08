package com.heg.linkedlist;
/*
Approach: Merge Sort
1. Find the middle node using slow and fast pointers.
2. Divide the list into two halves.
3. Recursively sort both halves.
4. Merge the two sorted lists.
*/
public class P007_SortLinkedListUsingMergeSort {

	 static class Node {
	        int data;
	        Node next;

	        Node(int data) {
	            this.data = data;
	        }
	    }

	    static Node mergeSort(Node head) {

	        if (head == null || head.next == null) {
	            return head;
	        }

	        // Find middle
	        Node slow = head;
	        Node fast = head.next;

	        while (fast != null && fast.next != null) {
	            slow = slow.next;
	            fast = fast.next.next;
	        }

	        // Divide list
	        Node second = slow.next;
	        slow.next = null;

	        // Sort both halves
	        Node left = mergeSort(head);
	        Node right = mergeSort(second);

	        // Merge sorted halves
	        return merge(left, right);
	    }

	    static Node merge(Node a, Node b) {

	        Node dummy = new Node(-1);
	        Node tail = dummy;

	        while (a != null && b != null) {

	            if (a.data <= b.data) {
	                tail.next = a;
	                a = a.next;
	            } else {
	                tail.next = b;
	                b = b.next;
	            }

	            tail = tail.next;
	        }

	        if (a != null) {
	            tail.next = a;
	        }

	        if (b != null) {
	            tail.next = b;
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

	        Node head = new Node(40);
	        head.next = new Node(10);
	        head.next.next = new Node(30);
	        head.next.next.next = new Node(20);
	        head.next.next.next.next = new Node(50);

	        System.out.println("Before sorting:");
	        printList(head);

	        head = mergeSort(head);

	        System.out.println("After sorting:");
	        printList(head);
	    }
	}