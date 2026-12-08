
package com.heg.tree;

public class P019MaximumValue {

    public static int findMax(P001Node root) {

        if (root == null) {
            throw new IllegalArgumentException("Tree is empty");
        }

        int left = root.left == null
                ? Integer.MIN_VALUE : findMax(root.left);

        int right = root.right == null
                ? Integer.MIN_VALUE : findMax(root.right);

        return Math.max(root.data, Math.max(left, right));
    }
}
