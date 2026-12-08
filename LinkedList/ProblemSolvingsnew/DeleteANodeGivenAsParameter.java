package ProblemSolvingsnew;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class DeleteANodeGivenAsParameter {

    Node head;

    void insertAtend(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    void deleteNode(Node node) {
        if (node == null || node.next == null) {
            return;
        }

        node.data = node.next.data;
        node.next = node.next.next;
    }

    void display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        DeleteANodeGivenAsParameter obj =
                new DeleteANodeGivenAsParameter();

        obj.insertAtend(10);
        obj.insertAtend(20);
        obj.insertAtend(30);
        obj.insertAtend(40);
        obj.insertAtend(50);

        obj.display();

        Node temp = obj.head.next.next;

        obj.deleteNode(temp);

        obj.display();
    }
}