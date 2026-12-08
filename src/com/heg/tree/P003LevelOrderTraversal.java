
package com.heg.tree;

import java.util.LinkedList;
import java.util.Queue;

public class P003LevelOrderTraversal {

    public static void levelOrder(P001Node root) {

        if (root == null) {
            return;
        }

        Queue<P001Node> queue = new LinkedList<>();

        queue.add(root);

        while (!queue.isEmpty()) {

            P001Node current = queue.poll();

            System.out.print(current.data + " ");

            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }
    }
}
