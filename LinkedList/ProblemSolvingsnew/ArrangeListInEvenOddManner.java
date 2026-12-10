package ProblemSolvingsnew;

public class ArrangeListInEvenOddManner {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static Node ArrangeListsOddEven(Node head){
        Node odd = new Node(-1);
        Node even = new Node(0);
        Node t1 = odd;
        Node t2 = even;
        Node temp = head;
        while (temp != null){
            if (temp.data %2 == 0){
                t2.next = temp;
                t2 = t2.next;
                temp = temp.next;
            }
            else{
                t1.next = temp;
                t1 = t1.next;
                temp = temp.next;
            }
        }
        odd = odd.next;
        even = even.next;
        t1.next = even;
        return odd;
    }
    static void display(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(11);
        Node d = new Node(61);
        Node e = new Node(40);
        Node f = new Node(13);
        Node g = new Node(10);
        Node h = new Node(8);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = g;
        g.next = h;

        display(a);
        Node anshead = ArrangeListsOddEven(a);
        display(anshead);
    }
}
