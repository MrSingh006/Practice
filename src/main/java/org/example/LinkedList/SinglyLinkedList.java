package org.example.LinkedList;

public class SinglyLinkedList {
    Node head;
    Node tail;
    int size = 0;

    public void insertFirst(int val)
    {
        Node node = new Node(val);
        if(size == 0)
        {
            head = node;
            tail = node;
        }
        else{
            node.next = head;
            head = node;
        }
        size++;
    }
    public void insertLast(int val)
    {
        Node node = new Node(val);
        if(size==0)
        {
            head = node;
            tail = node;
        }
        else{
            Node temp = head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = node;
            tail = node;
        }
        size++;
    }
    public void insertMid(int val,int index)
    {
        if(index == 0)
        {
            insertFirst(val);
        }
        else if(index == size)
        {
            insertLast(val);
        }
        else if(index>size)
        {
            throw new IndexOutOfBoundsException("Index greater than size");
        }
        else {
            Node node = new Node(val);
            Node temp = head;
            for(int i =0; i<index-1;i++)
            {
                temp = temp.next;
            }
            Node var = temp.next;
            temp.next = node;
            node.next = var;
            size++;
        }

    }

    public void display()
    {
        if(size==0)
        {
            System.out.println("LinkedList is Empty");
        }
        else{
            Node temp = head;
            System.out.print(temp.value);
            while(temp.next!=null)
            {
                temp = temp.next;
                System.out.print("->"+temp.value);
            }
        }
    }
}
