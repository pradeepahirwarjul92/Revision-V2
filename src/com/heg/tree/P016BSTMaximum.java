
package com.heg.tree;

public class P016BSTMaximum {

    public static int findMax(P001Node root) {

        if (root == null) {
            throw new IllegalArgumentException(
                    "Tree is empty");
        }

        while (root.right != null) {
            root = root.right;
        }

        return root.data;
    }
}
