
package com.heg.tree;

public class P006CountLeafNodes {

    public static int countLeafNodes(P001Node root) {

        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            return 1;
        }

        return countLeafNodes(root.left)
                + countLeafNodes(root.right);
    }
}
