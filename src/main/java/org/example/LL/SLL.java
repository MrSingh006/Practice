package org.example.LL;

public class SLL {
    Node head;
    int size;

    public void insertEnd(int val) {
        Node node = new Node(val);
        if(head == null) {
            head = node;
            size++;
            return;
        }

        Node temp  = head;

        while(temp.next != null) {
            temp = temp.next;
        }

        temp.next = node;
        size++;
    }

    public void insert(int val, int index){
        Node node  =new Node(val);
        int counter = 0;
        Node temp = head;
        while(counter < index)
        {
            temp = temp.next;
            counter++;
        }
//        Node var = temp.next;
        node.next = temp.next;
        temp.next = node;

        size++;
    }

    public void display(){
        Node temp = head;
        System.out.println(temp);
        while(temp.next != null)
        {
            temp = temp.next;
            System.out.println(temp);
        }
    }

    public int remove(int index)
    {
        Node temp =head;
        for(int i = 0; i<index-1;i++)
        {
            temp = temp.next;
        }
        int result = temp.next.value;
        temp.next = temp.next.next;
        size--;

        return result;
    }

}
