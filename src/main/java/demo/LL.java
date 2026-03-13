package demo;

public class LL {
    Node head;
    Node tail;
    int size;

    public LL()
    {
        this.size = 0;
    }

    public void insertFirst(int val)
    {
        Node node = new Node(val);
        node.next = head;
        head = node;
        if(tail == null)
        {
            tail = head;
        }
        size+=1;
    }

    public void insertMid(int val,int index)
    {
        if(index == 0)
        {
            insertFirst(val);
        }
        else
        {
            Node node  = new Node(val);
            Node temp = head;
            for(int i =0; i<index-1;i++)
            {
                temp = temp.next;
            }

        }
    }
    public void display()
    {
        Node temp = head;
        while(temp!=null)
        {
            System.out.print(temp.value+"->");
            temp=temp.next;
        }
        System.out.println("END");
    }
}
