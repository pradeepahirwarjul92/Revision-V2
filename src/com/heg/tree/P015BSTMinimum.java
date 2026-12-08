
package com.heg.tree;

public class P015BSTMinimum {

    public static int findMin(P001Node root) {

        if (root == null) {
            throw new IllegalArgumentException(
                    "Tree is empty");
        }

        while (root.left != null) {
            root = root.left;
        }

        return root.data;
    }

    public static P001Node findMinNode(P001Node root) {

        if (root == null) {
            return null;
        }

        while (root.left != null) {
            root = root.left;
        }

        return root;
    }
}
