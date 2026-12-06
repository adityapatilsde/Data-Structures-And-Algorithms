public class linkedlist {
    static public class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    static public void display(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data+" -> ");
            temp = temp.next;
        }
        System.out.print("NULL");
        System.out.println();
    }
    static public void deleteNode(Node node){
        node.data = node.next.data;
        node.next = node.next.next;
    }
    static public Node FindNthNodeFronEnd(Node head,int pos){
        int size = 0;
        Node temp = head;
        while (temp != null){
            size++;
            temp = temp.next;
        }
        int m = size - pos + 1;
        temp = head;

        for (int i = 1; i < m; i++){
            temp = temp.next;
        }
        return temp;
    }
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);

        a.next = b;
        b.next = c;
        c.next = d;

        display(a);
        deleteNode(b);
        display(a);

    }
}
