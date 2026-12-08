
package com.heg.tree;

public class P017BSTDelete {

    public static P001Node delete(
            P001Node root, int key) {

        if (root == null) {
            return null;
        }

        if (key < root.data) {

            root.left = delete(root.left, key);

        } else if (key > root.data) {

            root.right = delete(root.right, key);

        } else {

            // Case 1: No child
            if (root.left == null &&
                    root.right == null) {

                return null;
            }

            // Case 2: Only right child
            if (root.left == null) {
                return root.right;
            }

            // Case 2: Only left child
            if (root.right == null) {
                return root.left;
            }

            // Case 3: Two children

            P001Node successor =
                    P015BSTMinimum.findMinNode(root.right);

            root.data = successor.data;

            root.right = delete(
                    root.right, successor.data);
        }

        return root;
    }
}
