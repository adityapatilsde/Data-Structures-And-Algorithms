package ProblemSolvingsnew;

public class TwoSumDoublyLL {
    public static class Node{
        int data;
        Node next;
        Node prev;
        Node(int data){
            this.data = data;
        }
    }
    public static void checkTwoSum(Node head,int target){
        Node temp = head;
        Node h = head;
        while (temp.next != null){
            temp = temp.next;
        }
        while (h.data < temp.data){
            if(h.data + temp.data == target){
                System.out.println("Target found: pair : "+h.data+" "+temp.data);
                return;
            }
            else if(h.data + temp.data > target){
                temp = temp.prev;
            }
            else {
                h = h.next;
            }
        }
        System.out.println("Target not found");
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
        int target = 50;
        checkTwoSum(a,target);
    }
}
