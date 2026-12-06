package SinglyLinkedList;

class Nodes{
    int data;
    Node next;

    Nodes(int data){
        this.data = data;
    }

    static void display(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data+" -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    static void recursiveDisplay(Node head){
        if(head == null) return;
        Node temp = head;
        System.out.print(temp.data+" ");
        recursiveDisplay(temp.next);
    }

}
public class NormalAndRecursiveDisplay {
    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(10);
        Node c = new Node(15);
        Node d = new Node(20);

        a.next = b;
        b.next = c;
        c.next = d;

        Nodes.display(a);
        Nodes.recursiveDisplay(a);
    }
}
