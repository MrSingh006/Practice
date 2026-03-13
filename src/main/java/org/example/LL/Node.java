package org.example.LL;

public class Node {
    int value;
    Node next;

    public Node(int value) {
        this.value = value;
    }
    public Node(int value,Node next) {
        this.value = value;
        this.next = next;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
