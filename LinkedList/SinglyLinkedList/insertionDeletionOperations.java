package SinglyLinkedList;

class node{
    int data;
    node next;

    node(int data){
        this.data = data;
    }
}
public  class insertionDeletionOperations {
    node head = null;
    node tail = null;

    void insertAtEnd(int data){
        node temp = new node(data);
        if(head == null){
            head = temp;
        }
        else {
            tail.next = temp;
        }
        tail = temp;
    }
    void insertAtHead(int data){
        node temp = new node(data);
        if(head == null){
            head = temp;
            tail = temp;
        }
        else{
            temp.next = head;
            head = temp;
        }
    }
    void insertAtPos(int pos,int data) {
        node t = new node(data);
        node temp = head;

        if (pos == findlen()) {
            insertAtEnd(data);
            return;
        } else if (pos == 0) {
            insertAtHead(data);
            return;
        }
        else if(pos < 1 || pos > findlen()){
            System.out.println("Invalid position");
            return;
        }
            for (int i = 1; i < pos - 1; i++) {
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
    }
    void deleteAtpos(int pos){
        if(pos < 0 ){
            System.out.println("Invalid position");
            return;
        }
        if(head == null){
            System.out.println("List is empty");
            return;
        }
        if(pos == 0){
            head = head.next;

            if(head == null){
                tail = null;
            }
            return;
        }

        node temp = head;
        for(int i = 1; i < pos && temp != null; i++){
            temp = temp.next;
        }
        if(temp == null || temp.next == null){
            System.out.println("Invalid index");
            return;
        }
        if(temp.next == tail){
            tail = temp;
        }
        temp.next = temp.next.next;

    }
     void display(){
       node temp = head;
        while (temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
         System.out.println();
    }
    int findlen(){
        node temp = head;
        int count = 0;
        while (temp != null){
            count++;
            temp = temp.next;
        }
        return count;
    }

    public static void main(String[] args) {
       insertionDeletionOperations ll = new insertionDeletionOperations();
       ll.insertAtEnd(10);
       ll.insertAtEnd(20);
       ll.insertAtEnd(30);

       ll.display();

       ll.insertAtHead(5);
       ll.display();

       ll.insertAtPos(2,8);
       ll.display();

       ll.deleteAtpos(3);
       ll.display();
    }
}
