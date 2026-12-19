public class LinkedList {

    Node head;

    LinkedList(){
        this.head = null;
    }

    public boolean isEmpty(){
        if(this.head == null){
            return true;
        }else{
            return false;
        }
    }

    // Task 1 --> Insert At the Front
    public void insertAtFront(int data){
        Node newNode = new Node(data);
        if(isEmpty()){
            this.head = newNode;
        }else{
            newNode.next = this.head;
            this.head = newNode;
        }
    }

    // Task 2 --> Insert At the End
    public void insertAtEnd(int data){
        Node newNode = new Node(data);
        if(isEmpty()){
            this.head = newNode;
        }else{
            Node temp = this.head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    // Task 3--> InsertAtSpecificPoint
    public void insertAtSpecificPoint(int data,int checkValue){
        Node newNode = new Node(data);
        if(isEmpty()){
            this.head = newNode;
        }else{
            Node temp = this.head;
            while(temp != null){
                if(temp.data == checkValue){
                    newNode.next = temp.next;
                    temp.next = newNode;
                }
                temp = temp.next;
            }
        }
    }

    // Task 4 --> Print LinkedList
    public void printLinkedList(){
        if(isEmpty()){
            System.out.println("Linked List is Empty");
        }else{
            Node temp = this.head;
            while(temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    // Task 5 --> Delete At Front
    public void deleteAtFront(){
        if(isEmpty()){
            return;
        }else if(this.head.next == null){
            this.head = null;
        }else{
            this.head = this.head.next;
        }
    }

    // Task 6 --> Delete At End
    public void deleteAtEnd(){
        if(isEmpty()){
            return;
        }else if(this.head.next == null){
            this.head = null;
        }else{
            Node temp = this.head;
            while(temp.next.next != null){
                temp = temp.next;
            }
            temp.next = null;
        }
    }

    // Task 7 --> Delete At Specific Point
    public void deleteAtSpecificPoint(int deletedValued){
        if(isEmpty()){
            return;
        }else if(this.head.next == null){
            this.head = null;
        }else{
            Node temp = this.head;
            Node prev = this.head;
            while(temp != null){
                if(temp.data == deletedValued){
                    prev.next = temp.next;
                    temp.next  = null;
                }
                temp = prev;
                temp = temp.next;
            }
        }
    }
}
