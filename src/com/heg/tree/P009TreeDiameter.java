
package com.heg.tree;

public class P009TreeDiameter {

    public static int diameter(P001Node root) {

        int[] diameter = new int[1];

        height(root, diameter);

        return diameter[0];
    }

    private static int height(
            P001Node root, int[] diameter) {

        if (root == null) {
            return 0;
        }

        int leftHeight = height(root.left, diameter);

        int rightHeight = height(root.right, diameter);

        diameter[0] = Math.max(
                diameter[0],
                leftHeight + rightHeight
        );

        return 1 + Math.max(leftHeight, rightHeight);
    }
}
