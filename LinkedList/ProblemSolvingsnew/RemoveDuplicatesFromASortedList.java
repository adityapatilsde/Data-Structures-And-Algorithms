package ProblemSolvingsnew;

public class RemoveDuplicatesFromASortedList {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static Node RemoveDuplicates(Node head){
        Node temp = head;
        while (temp != null && temp.next != null){
            if(temp.data == temp.next.data){
                temp.next = temp.next.next;
            }
            else{
                temp = temp.next;
            }
        }
        return head;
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
        Node c = new Node(2);
        Node c1 = new Node(2);
        Node d = new Node(3);
        Node e = new Node(5);
        Node f = new Node(5);
        a.next = b;
        b.next = c;
        c.next = c1;
        c1.next = d;
        d.next = e;
        e.next = f;

        display(a);
        Node anshead = RemoveDuplicates(a);
        display(anshead);
    }
}
