package SinglyLinkedList;

class Nodess{
    int data;
    Nodess next;

    Nodess(int data){
        this.data = data;
    }

    static void recReverseDisplay(Nodess head){
        if (head == null) return;
        recReverseDisplay(head.next);
        System.out.print(head.data+" ");
    }
}
public class RecursiveReverseDisplay {
    public static void main(String[] args) {
        Nodess a = new Nodess(10);
        Nodess b = new Nodess(20);
        Nodess c = new Nodess(30);

        a.next = b;
        b.next = c;

        Nodess.recReverseDisplay(a);
    }
}
