
package com.heg.tree;

public class P005CountTreeNodes {

    public static int countNodes(P001Node root) {

        if (root == null) {
            return 0;
        }

        return 1
                + countNodes(root.left)
                + countNodes(root.right);
    }
}
