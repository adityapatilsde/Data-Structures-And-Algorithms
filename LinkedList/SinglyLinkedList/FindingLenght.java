package SinglyLinkedList;

class Nodesss{
    int data;
    Nodesss next;

    Nodesss(int data){
        this.data = data;
    }

    static int lenght(Node head){
        int count = 0;
        while (head != null){
            count++;
            head = head.next;
        }
        return count;
    }
}
public class FindingLenght {
    static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);

        a.next = b;
        b.next = c;

        System.out.println(Nodesss.lenght(a));
    }
}
