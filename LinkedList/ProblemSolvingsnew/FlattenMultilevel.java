package ProblemSolvingsnew;

public class FlattenMultilevel {
    public static class Node{
        int data;
        Node next;
        Node prev;
        Node child;

        Node(int data){
            this.data = data;
        }
    }
    public static Node flatten(Node head){
        Node temp = head;
        while (temp != null){
            Node t = temp.next;
            if(temp.child != null){
                Node c = flatten(temp.child);
                temp.next = c;
                c.prev = temp;
                while (c.next != null){
                    c = c.next;
                }
                c.next = t;
                if(t != null) t.prev = c;
            }
            temp.child = null;
            temp = t;
        }
        return head;
    }
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);

        a.prev = null;
        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;
        e.next = f;
        f.prev = e;
        e.next = null;

        Node g = new Node(7);
        Node h = new Node(8);
        Node i = new Node(9);
        Node j = new Node(10);

        c.child = g;
        g.prev = null;
        g.next = h;
        h.prev = g;
        h.next = i;
        i.prev = h;
        i.next = j;
        j.prev = i;
        j.next = null;

        Node k = new Node(11);
        Node l = new Node(12);

        h.child = k;
        k.prev = null;
        k.next = l;
        l.prev = k;
        l.next = null;

        Node head = flatten(a);
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
