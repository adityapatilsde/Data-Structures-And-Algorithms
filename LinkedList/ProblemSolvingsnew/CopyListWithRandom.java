
package ProblemSolvingsnew;

public class CopyListWithRandom {

    static class Node {
        int data;
        Node next;
        Node random;

        Node(int data) {
            this.data = data;
        }
    }

    public Node copyRandomList(Node head) {

        if (head == null) return null;
        Node temp1 = head;

        while (temp1 != null) {
            Node t = new Node(temp1.data);

            t.next = temp1.next;
            temp1.next = t;

            temp1 = t.next;
        }
        temp1 = head;

        while (temp1 != null) {
            if (temp1.random != null)
                temp1.next.random = temp1.random.next;

            temp1 = temp1.next.next;
        }
        Node head2 = head.next;
        temp1 = head;
        Node temp2 = head2;

        while (temp1 != null) {

            temp1.next = temp2.next;
            temp1 = temp1.next;

            if (temp1 != null) {
                temp2.next = temp1.next;
                temp2 = temp2.next;
            }
        }

        return head2;
    }

    // Display list
    static void display(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");

            if (temp.random != null)
                System.out.print("(Random: " + temp.random.data + ") ");

            else
                System.out.print("(Random: null) ");

            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        CopyListWithRandom obj = new CopyListWithRandom();

        Node a = new Node(7);
        Node b = new Node(13);
        Node c = new Node(11);
        Node d = new Node(10);
        Node e = new Node(1);

        // Connecting next pointers
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        // Connecting random pointers
        a.random = null;
        b.random = a;
        c.random = e;
        d.random = c;
        e.random = a;

        System.out.println("Original List:");
        display(a);

        Node copy = obj.copyRandomList(a);

        System.out.println("Copied List:");
        display(copy);

        System.out.println("Original List After Copying:");
        display(a);
    }
}
