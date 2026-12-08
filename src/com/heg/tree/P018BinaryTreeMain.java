
package com.heg.tree;

public class P018BinaryTreeMain {

    public static void main(String[] args) {

        // Create Binary Tree

        P001Node root = new P001Node(1);

        root.left = new P001Node(2);
        root.right = new P001Node(3);

        root.left.left = new P001Node(4);
        root.left.right = new P001Node(5);

        root.right.left = new P001Node(6);
        root.right.right = new P001Node(7);


        // Tree Traversals

        System.out.print("Inorder: ");
        P002TreeTraversals.inorder(root);

        System.out.print("\nPreorder: ");
        P002TreeTraversals.preorder(root);

        System.out.print("\nPostorder: ");
        P002TreeTraversals.postorder(root);

        System.out.print("\nLevel Order: ");
        P003LevelOrderTraversal.levelOrder(root);


        // Tree Operations

        System.out.println("\n\nHeight: "
                + P004TreeHeight.height(root));

        System.out.println("Total Nodes: "
                + P005CountTreeNodes.countNodes(root));

        System.out.println("Leaf Nodes: "
                + P006CountLeafNodes.countLeafNodes(root));

        System.out.println("Internal Nodes: "
                + P007CountInternalNodes.countInternalNodes(root));


        // Advanced Problems

        System.out.println("Diameter: "
                + P009TreeDiameter.diameter(root));

        System.out.println("Is Balanced: "
                + P012BalancedBinaryTree.isBalanced(root));


        // BST Operations

        P001Node bst = null;

        bst = P013BSTInsert.insert(bst, 50);
        bst = P013BSTInsert.insert(bst, 30);
        bst = P013BSTInsert.insert(bst, 70);
        bst = P013BSTInsert.insert(bst, 20);
        bst = P013BSTInsert.insert(bst, 40);
        bst = P013BSTInsert.insert(bst, 60);
        bst = P013BSTInsert.insert(bst, 80);

        System.out.print("\n\nBST Before Deletion: ");
        P002TreeTraversals.inorder(bst);

        System.out.println("\nSearch 40: "
                + P014BSTSearch.search(bst, 40));

        System.out.println("Minimum: "
                + P015BSTMinimum.findMin(bst));

        System.out.println("Maximum: "
                + P016BSTMaximum.findMax(bst));

        // Delete node 50
        bst = P017BSTDelete.delete(bst, 50);

        System.out.print("BST After Deletion: ");
        P002TreeTraversals.inorder(bst);

        System.out.println();
    }
}
