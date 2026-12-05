package com.heg.tree;

import java.util.LinkedList;
import java.util.Queue;

class Node {
	int data;
	Node left;
	Node right;

	Node(int data) {
		this.data = data;
		left = null;
		right = null;
	}
}

public class BinaryTreeDemo {

	static void inorder(Node root) {

		if (root == null) {
			return;
		}

		inorder(root.left);

		System.out.print(root.data + " ");

		inorder(root.right);

	}

	static void preorderV1(Node root) {
		if (root == null) {
			return;
		}

		System.out.print(root.data + " ");
		preorder(root.left);
		preorder(root.right);
	}

	static void preorder(Node root) {

		if (root == null) {
			System.out.println("root is NULL -> returning");
			return;
		}

		System.out.println("Entering node: " + root.data);

		System.out.println("PRINTING: " + root.data);
		System.out.print(root.data + " ");

		System.out.println("\nAt node " + root.data + " -> Going LEFT");
		preorder(root.left);

		System.out.println("Back to node: " + root.data);
		System.out.println("At node " + root.data + " -> Going RIGHT");
		preorder(root.right);

		System.out.println("Returning from node: " + root.data);
	}

	static void postorder(Node root) {

		if (root == null) {
			return;
		}

		postorder(root.left);

		postorder(root.right);

		System.out.print(root.data + " ");
	}

	static void levelOrder(Node root) {

		if (root == null) {
			return;
		}

		Queue<Node> q = new LinkedList<>();
		q.add(root);

		while (!q.isEmpty()) {
			Node current = q.poll();

			System.out.print(current.data + " ");

			if (current.left != null) {
				q.add(current.left);
			}

			if (current.right != null) {
				q.add(current.right);
			}
		}

		/*
		 * Add root to queue. Remove the front node. Print that node. Add its left child
		 * (if exists). Add its right child (if exists). Repeat until queue becomes
		 * empty.
		 */

	}

	static int height(Node root) {
		if (root == null) {
			return -1;
		}

		int leftHeight = height(root.left);
		int rightHeight = height(root.right);

		return 1 + Math.max(leftHeight, rightHeight);

	}
	
	
	static int countNodes(Node root) {
		if(root == null) {
			return 0;
		}
		
		return 1 	+ countNodes(root.left) 
					+ countNodes(root.right);
	}
	
	
	static int countLeafNodes(Node root) {
		if(root == null) {
			return 0;
		}
		
		if(root.left == null && root.right == null) {
			return 1;
		}
		
		return countLeafNodes(root.left) + countLeafNodes(root.right);
		
	}
	
	
	static int countInternalNodes(Node root) {
		if(root == null) {
			return 0;
		}
		
		if(root.left== null && root.right == null) {
			return 0;
		}
		
		return 1 + countInternalNodes(root.left) + countInternalNodes(root.right);
	}

	public static void main(String[] args) {
		Node root = new Node(1);

		root.left = new Node(2);
		root.right = new Node(3);

		root.left.left = new Node(4);
		root.left.right = new Node(5);

		root.right.left = new Node(6);
		root.right.right = new Node(7);

		// System.out.print("Inorder : ");
		// inorder(root); // - >Left Root Right

		// System.out.print("\nPreorder ");
		// preorder(root); // root-left-right

		// System.out.print("\nPostorder ");
		// postorder(root); // left-right-root

		// levelOrder(root);

		System.out.println("Height :: " + height(root));
		
		System.out.println("Count nodes :: " +countNodes(root));
		
		System.out.println("Count Leaf :: " +countLeafNodes(root));
		
		System.out.println("countInternalNodes :: " + countInternalNodes(root));
	}

}
