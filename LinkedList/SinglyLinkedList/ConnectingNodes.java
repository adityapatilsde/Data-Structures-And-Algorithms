package SinglyLinkedList;

class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
    }

    public static void display(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data+" -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}
public class ConnectingNodes {
    static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(10);
        Node c = new Node(15);
        Node d = new Node(20);

        a.next = b;
        b.next = c;
        c.next = d;

        Node.display(a);
    }
}
