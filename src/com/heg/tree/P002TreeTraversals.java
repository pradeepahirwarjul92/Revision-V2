
package com.heg.tree;

public class P002TreeTraversals {

    // Left -> Root -> Right
    public static void inorder(P001Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // Root -> Left -> Right
    public static void preorder(P001Node root) {

        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");

        preorder(root.left);
        preorder(root.right);
    }

    // Left -> Right -> Root
    public static void postorder(P001Node root) {

        if (root == null) {
            return;
        }

        postorder(root.left);
        postorder(root.right);

        System.out.print(root.data + " ");
    }
}
