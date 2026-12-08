
package com.heg.tree;

public class P007CountInternalNodes {

    public static int countInternalNodes(P001Node root) {

        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            return 0;
        }

        return 1
                + countInternalNodes(root.left)
                + countInternalNodes(root.right);
    }
}
