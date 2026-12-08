
package com.heg.tree;

public class P012BalancedBinaryTree {

    public static boolean isBalanced(P001Node root) {

        return checkHeight(root) != -1;
    }

    private static int checkHeight(P001Node root) {

        if (root == null) {
            return 0;
        }

        int left = checkHeight(root.left);

        if (left == -1) {
            return -1;
        }

        int right = checkHeight(root.right);

        if (right == -1) {
            return -1;
        }

        if (Math.abs(left - right) > 1) {
            return -1;
        }

        return 1 + Math.max(left, right);
    }
}
