package com.heg.tree;

public class AdvancedBinaryTreeProblems {

	static boolean isIdentical(Node p, Node q) {

		if (p == null && q == null) {
			return true;
		}

		if (p == null || q == null) {
			return false;
		}

		return p.data == q.data && isIdentical(p.left, q.left) && isIdentical(p.right, q.right);

	}

	static int heightForDiameter(Node root) {

		int diameter = 0;

		if (root == null) {
			return 0;
		}

		int left = heightForDiameter(root.left);
		int right = heightForDiameter(root.right);

		diameter = Math.max(diameter, left + right);

		return 1 + Math.max(left, right);
	}

	static Node lowestComminAncestor(Node root, Node p, Node q) {

		if (root == null || root == p || root == q) {
			return root;
		}

		Node left = lowestComminAncestor(root.left, p, q);

		Node right = lowestComminAncestor(root.right, p, q);

		if (left != null && right != null) {
			return root;
		}

		return (left != null) ? left : right;

	}

	static Node invertTree(Node root) {

		if (root == null) {
			return null;
		}

		Node temp = root.left;
		root.left = root.right;
		root.right = temp;
		invertTree(root.left);
		invertTree(root.right);
		return root;

	}

	static int checkHeight(Node root) {

		if (root == null) {
			return 0;
		}

		int left = checkHeight(root.left);

		if (left == -1)
			return -1;

		int right = checkHeight(root.right);
		if (right == -1)
			return -1;

		if (Math.abs(left - right) > 1) {
			return -1;
		}

		return 1 + Math.max(left, right);

	}

	static boolean isBalanced(Node root) {
		return checkHeight(root) != -1;
	}
}
