package com.heg.linkedlist;

import java.util.PriorityQueue;

public class P002_MergeKSortedLinkedLists {

	 static class Node {
	        int data;
	        Node next;

	        Node(int data) {
	            this.data = data;
	        }
	    }
	 
	 static Node mergeKLists(Node[] lists) {

	        PriorityQueue<Node> pq =
	            new PriorityQueue<>(
	                (a, b) -> Integer.compare(a.data, b.data)
	            );

	        for (Node node : lists) {
	            if (node != null) {
	                pq.offer(node);
	            }
	        }

	        Node dummy = new Node(-1);
	        Node tail = dummy;

	        while (!pq.isEmpty()) {

	            Node smallest = pq.poll();

	            tail.next = smallest;
	            tail = tail.next;

	            if (smallest.next != null) {
	                pq.offer(smallest.next);
	            }
	        }

	        tail.next = null;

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

	        Node[] lists = new Node[3];

	        // List 1: 1 -> 4 -> 7
	        lists[0] = new Node(1);
	        lists[0].next = new Node(4);
	        lists[0].next.next = new Node(7);

	        // List 2: 2 -> 5 -> 8
	        lists[1] = new Node(2);
	        lists[1].next = new Node(5);
	        lists[1].next.next = new Node(8);

	        // List 3: 3 -> 6 -> 9
	        lists[2] = new Node(3);
	        lists[2].next = new Node(6);
	        lists[2].next.next = new Node(9);

	        System.out.println("Merged LinkedList:");

	        Node result = mergeKLists(lists);

	        printList(result);
	    }
}
