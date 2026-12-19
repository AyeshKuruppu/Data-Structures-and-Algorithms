public class CircularLinkedList {

    CircularNode head;

    public CircularLinkedList(){
        this.head = null;
    }

    public boolean isEmpty(){
        if(this.head == null){
            return true;
        }else{
            return false;
        }
    }

    public void insertAtFront(int data){
        CircularNode newNode = new CircularNode(data);
        if(isEmpty()){
            this.head = newNode;
            head.next = this.head;
        }else{
            CircularNode last = this.head;
            while(last.next != head){
                last = last.next;
            }
            newNode.next = this.head;
            last.next = newNode;
            this.head= newNode;
        }
    }

    public void insertAtEnd(int data){
        CircularNode newNode = new CircularNode(data);
        if(isEmpty()){
            this.head = newNode;
            head.next = this.head;
        }else{
            CircularNode last = this.head;
            while(last.next != head){
                last = last.next;
            }
            newNode.next = this.head;
            last.next = newNode;
        }
    }

    public void displayItems(){
        if(isEmpty()){
            System.out.println("Linked List is Empty");
            return;
        }
        CircularNode temp = this.head;
        do{
            System.out.print(temp.data + " ");
            temp = temp.next;
        }while(temp != head);
        System.out.println();
    }

    public void deleteAtFront(){
        if(isEmpty()){
            System.out.println("Linked List is Empty");
            return;
        }else if(this.head.next == this.head){
            this.head = null;
        }else{
            CircularNode last = this.head;
            while(last.next != this.head){
                last = last.next;
            }
            last.next = head.next;
            head = head.next;
        }
    }

    public void deleteAtEnd(){
        if(isEmpty()){
            System.out.println("Linked List is Empty");
            return;
        }else if(this.head.next == this.head){
            this.head = null;
        }else{
            CircularNode last = this.head;
            while(last.next.next != this.head){
                last = last.next;
            }
            last.next = this.head;
        }
    }
}
