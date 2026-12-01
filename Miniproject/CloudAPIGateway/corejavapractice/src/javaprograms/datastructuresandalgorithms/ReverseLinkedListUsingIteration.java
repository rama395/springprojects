package javaprograms.datastructuresandalgorithms;

import org.w3c.dom.Node;

public class ReverseLinkedListUsingIteration {
    Node head;

    public class Node {
        int data;
        Node next;

        public Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }

        public int getData() {
            return data;
        }

        public void setData(int data) {
            this.data = data;
        }

        public Node getNext() {
            return next;
        }

        public void setNext(Node next) {
            this.next = next;
        }
    }

    public ReverseLinkedListUsingIteration() {
        head = null;
    }

    public void insert(int data) {
        if (head == null) {
            head = new Node(data, null);
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = new Node(data, null);
        }
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    void reverseLinkedListUsingIteration() {
        Node p = head;
        Node q = head.next;
        if (head.next == null) {
            return;
        } else {
            p.next = null;
            while (q != null) {
                p = q;
                q = q.next;
                p.next = head;
                head = p;
            }
        }
    }
    public int getCount()
    {
        int n=0;
        Node temp=head;
        while(temp!=null)
        {
            n++;
            temp=temp.next;
        }
        return n;
    }

    public static void main(String[] args) {
        ReverseLinkedListUsingIteration linkedListUsingIteration = new ReverseLinkedListUsingIteration();
        linkedListUsingIteration.insert(10);
        linkedListUsingIteration.insert(20);
        linkedListUsingIteration.insert(30);
        linkedListUsingIteration.insert(40);
        System.out.println("Before reversing linkedlist:");
        linkedListUsingIteration.display();
        linkedListUsingIteration.reverseLinkedListUsingIteration();
        System.out.println("After reversing:");
        linkedListUsingIteration.display();
        System.out.println(linkedListUsingIteration.getCount());
    }
}
