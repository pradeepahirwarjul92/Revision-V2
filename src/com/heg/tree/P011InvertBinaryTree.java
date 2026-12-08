
package com.heg.tree;

public class P011InvertBinaryTree {

    public static P001Node invertTree(P001Node root) {

        if (root == null) {
            return null;
        }

        P001Node temp = root.left;

        root.left = root.right;

        root.right = temp;

        invertTree(root.left);

        invertTree(root.right);

        return root;
    }
}
