package org.example.LL;

import java.util.LinkedList;

public class LLMain {
    public static void main(String[] args) {
        SLL sll = new SLL();
        sll.insertEnd(5);
        sll.insertEnd(7);
        sll.insertEnd(9);
        sll.insertEnd(11);
        sll.display();
        System.out.println(sll.remove(2));
        sll.display();

        LinkedList<Integer> ll = new LinkedList<>();

    }
}
