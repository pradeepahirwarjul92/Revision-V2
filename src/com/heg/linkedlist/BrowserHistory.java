package com.heg.linkedlist;
class BrowserHistory {

    class Node {
        String url;
        Node prev, next;

        Node(String url) {
            this.url = url;
        }
    }

    Node current;

    BrowserHistory(String homepage) {
        current = new Node(homepage);
    }

    void visit(String url) {
        Node newNode = new Node(url);

        current.next = newNode;
        newNode.prev = current;

        current = newNode;
    }

    String back() {
        if (current.prev != null) {
            current = current.prev;
        }

        return current.url;
    }

    String forward() {
        if (current.next != null) {
            current = current.next;
        }

        return current.url;
    }
}