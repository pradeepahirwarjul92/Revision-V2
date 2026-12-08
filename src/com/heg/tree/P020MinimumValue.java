
package com.heg.tree;

public class P020MinimumValue {

    public static int findMin(P001Node root) {

        if (root == null) {
            throw new IllegalArgumentException("Tree is empty");
        }

        int left = root.left == null
                ? Integer.MAX_VALUE : findMin(root.left);

        int right = root.right == null
                ? Integer.MAX_VALUE : findMin(root.right);

        return Math.min(root.data, Math.min(left, right));
    }
}
