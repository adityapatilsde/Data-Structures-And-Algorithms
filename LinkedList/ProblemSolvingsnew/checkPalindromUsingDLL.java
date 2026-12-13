package ProblemSolvingsnew;

public class checkPalindromUsingDLL {
    public static class Node{
        int data;
        Node next;
        Node prev;
        Node(int data){
            this.data = data;
        }
    }
    public static void checkPalindrom(Node head){
        Node temp = head;
        while (temp.next != null){
            temp = temp.next;
        }
        Node tail = temp;
        temp = head;
        while (temp != null){
            if(temp.data != tail.data){
                System.out.println("Not a palindrome");
                return;
            }
            temp = temp.next;
            tail = tail.prev;
        }
        System.out.println("Is palindrome");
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
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(2);
        Node e = new Node(1);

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
        checkPalindrom(a);
    }
}
