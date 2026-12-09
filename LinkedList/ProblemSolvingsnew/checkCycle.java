package ProblemSolvingsnew;

public class checkCycle {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static boolean hasCycle(Node head){
        if(head == null){
            return false;
        }
        if(head.next == null){
            return false;
        }
        Node slow = head;
        Node fast = head;

        while (fast != null){
            if(slow.next == null) return false;
            slow = slow.next;
            if(fast.next == null) return false;
            fast = fast.next.next;
            if(fast == slow){
                return true;
            }
        }
        return false;
    }

   public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(2);
        Node c = new Node(0);
        Node d = new Node(4);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = b;
       System.out.println("Cycle existence: "+hasCycle(a));
    }
}
