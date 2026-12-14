package DoublyLinkedList;

public class DeleteOperations {
    public static class Node{
        int data;
        Node next;
        Node prev;
        Node(int data){
            this.data = data;
        }
    }
    public static Node deleteAtBeg(Node head){
        if(head == null){
            System.out.println("List is empty");
            return null;
        }
        head = head.next;
        head.prev = null;
        return head;
    }
    public static Node deleteAtEnd(Node head){
        if(head == null){
            System.out.println("List is empty");
            return null;
        }
        if(head.next == null){
            head = null;
            return null;
        }
        Node temp = head;
        while (temp.next.next != null){
            temp = temp.next;
        }
        temp.next.prev = null;
        temp.next = null;
        return head;
    }
    public static void deleteAtindex(Node head,int idx){
        if(head == null || idx < 0){
            System.out.println("Invalid position");
            return;
        }
        if(idx == 0){
            deleteAtBeg(head);
            return;
        }
        Node temp = head;
        for(int i = 1; i < idx && temp != null; i++){
            temp = temp.next;
        }
        if(temp == null){
            System.out.println("Invalid position");
            return;
        }
        temp.next = temp.next.next;
        if(temp.next != null) temp.next.prev = temp;
    }
    public static void display(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);

        a.prev = null;
        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;
        e.next = null;

        display(a);
       a =  deleteAtBeg(a);
        display(a);
       a = deleteAtEnd(a);
       display(a);
       deleteAtindex(a,1);
       display(a);
    }
}
