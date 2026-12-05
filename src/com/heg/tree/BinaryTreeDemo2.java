package com.heg.tree;

public class BinaryTreeDemo2 {
	

	static void inorder(Node root) {

		if (root == null) {
			return;
		}

		inorder(root.left);

		System.out.print(root.data + " ");

		inorder(root.right);

	}
	
	
	static Node insert(Node root, int value) {
		
		if(root == null) {
			return new Node(value);
		}
		
		
		if(value < root.data) {
			root.left = insert(root.left,value);
		}else if(value > root.data) {
			root.right = insert(root.right,value);
		}
		
		return root;
	}
	
	
	static boolean search(Node root, int key) {
		
		if(root == null) {
			return false;
		}
		
		if(root.data == key) {
			return true;
		}
		
		if(key < root.data) {
			return search(root.left,key);
		}
		
		return search(root.right,key);
		
	}
	
	
	static int findMin(Node root) {
		if(root == null) {
			throw new IllegalArgumentException("Tree is empty");
		}
		
		while(root.left != null) {
			root = root.left;
		}
		
		return root.data;
	}

	
	static Node finMinNode(Node root) {
		while(root.left != null) {
			root= root.left;
		}
		return root;
	}
	
	static int findMax(Node root) {

	    if (root == null) {
	        throw new IllegalArgumentException("Tree is empty");
	    }

	    while (root.right != null) {
	        root = root.right;
	    }

	    return root.data;
	}

	
	static Node delete(Node root, int key) {
		if(root == null) {
			return null;
		}
		
		if(key < root.data) {
			root.left = delete(root.left,key);
		}else if(key > root.data) {
			root.right = delete(root.right,key);
		}else {
			
			//no child
			
			if(root.left == null && root.right == null) {
				return null;
			}
			
			//only right child
			if(root.left == null) {
				return root.right;
			}
			if(root.right == null) {
				return root.left;
			}
			
			//Two children
			Node successor = finMinNode(root.right);
			
			root.data = successor.data;
			root.right = delete(root.right,successor.data);
			
			
		}
		return root;
	}
	public static void main(String[] args) {
		 Node root = null;

	        root = insert(root, 50);
	        root = insert(root, 30);
	        root = insert(root, 70);
	        root = insert(root, 20);
	        root = insert(root, 40);
	        root = insert(root, 60);
	        root = insert(root, 80);

	        System.out.print("Before deletion: ");
	        inorder(root);

	        // Delete 50
	        root = delete(root, 50);

	        System.out.print("\nAfter deletion: ");
	        inorder(root);
		

	
	}

}
