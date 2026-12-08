
package com.heg.tree;

public class P008IdenticalTrees {

    public static boolean isIdentical(
            P001Node p, P001Node q) {

        if (p == null && q == null) {
            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        return p.data == q.data
                && isIdentical(p.left, q.left)
                && isIdentical(p.right, q.right);
    }
}
