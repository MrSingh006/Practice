package org.example.LinkedList;

public class Driver {
    public static void main(String[] args) {
        SinglyLinkedList sll = new SinglyLinkedList();
        sll.display();
        sll.insertFirst(11);
        sll.insertFirst(9);
        sll.insertFirst(7);
        sll.insertFirst(5);
        sll.insertFirst(3);
        sll.insertLast(15);
        sll.insertLast(19);
        sll.insertMid(14,5);
        sll.insertMid(16,7);
        sll.insertMid(1,0);
        // sll.insertMid(20,11);
        sll.display();
        System.out.println("\nHead => "+sll.head.value);
        System.out.println("Tail => "+sll.tail.value);
        System.out.println("Size=> "+sll.size);
    }
}
