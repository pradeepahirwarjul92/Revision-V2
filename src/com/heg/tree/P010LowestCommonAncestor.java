
package com.heg.tree;

public class P010LowestCommonAncestor {

    public static P001Node lowestCommonAncestor(
            P001Node root,
            P001Node p,
            P001Node q) {

        if (root == null || root == p || root == q) {
            return root;
        }

        P001Node left = lowestCommonAncestor(
                root.left, p, q);

        P001Node right = lowestCommonAncestor(
                root.right, p, q);

        if (left != null && right != null) {
            return root;
        }

        return left != null ? left : right;
    }
}
