public class DoublyLinkedList{

    DoublyNode head;

    public DoublyLinkedList(){
        this.head = null;
    }

    public boolean isEmpty(){
        if(this.head == null){
            return true;
        }else{
            return false;
        }
    }

    public void insertAtBeginning(int value) {
        DoublyNode newNode = new DoublyNode(value);
        if (isEmpty()) {
            this.head = newNode;
        }else{
            newNode.next = this.head;
            this.head.prev = newNode;
            this.head = newNode;
        }
    }

    public void insertAtEnd(int value){
        DoublyNode newNode = new DoublyNode(value);
        if(isEmpty()){
            this.head = newNode;
        }else{
            DoublyNode temp = this.head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.prev = temp;
        }
    }

    public void forwardTraves(){
        if(isEmpty()){
            System.out.println("Linked List is Empty");
        }else{
            DoublyNode temp = this.head;
            while(temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    public void backwardTraves(){
        if(isEmpty()){
            System.out.println("Linked List is Empty");
        }else{
            DoublyNode temp = this.head;
            while(temp.next != null){
                temp = temp.next;
            }
            while(temp != null){
                System.out.print(temp.data + " ");
                temp = temp.prev;
            }
            System.out.println();
        }
    }

    public void deleteAtFront(){
        if(isEmpty()){
            return;
        }else if(this.head.next == null){
            this.head = null;
        }else{
            DoublyNode temp = this.head;
            head = head.next;
            head.prev = null;
            temp.next = null;
        }
    }

    public void deleteAtEnd(){
        if(isEmpty()){
            return;
        }else if(this.head.next == null){
            this.head = null;
        }else{
            DoublyNode temp = this.head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.prev.next = null;
            temp.prev = null;

        }
    }
}
