
package com.heg.tree;

public class P013BSTInsert {

    public static P001Node insert(
            P001Node root, int value) {

        if (root == null) {
            return new P001Node(value);
        }

        if (value < root.data) {

            root.left = insert(root.left, value);

        } else if (value > root.data) {

            root.right = insert(root.right, value);
        }

        return root;
    }
}
