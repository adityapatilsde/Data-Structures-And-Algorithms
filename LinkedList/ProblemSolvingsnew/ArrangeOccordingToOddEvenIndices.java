package ProblemSolvingsnew;

public class ArrangeOccordingToOddEvenIndices {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static Node ArrangeOddevenIndices(Node head){
        Node temp = head;
        Node odd = new Node(-1);
        Node even = new Node(0);
        Node t1 = odd;
        Node t2 = even;
        while (temp != null){
            t1.next = temp;
            temp = temp.next;
            t1 = t1.next;

            t2.next = temp;
            if (temp == null) break;
            temp = temp.next;
            t2 = t2.next;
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
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        display(a);
        Node anshead = ArrangeOddevenIndices(a);
        display(anshead);
    }
}
