package LinkedListQueue;

public class Queue {

    QueueNode front;
    QueueNode rear;

    public Queue(){
        this.front = null;
        this.rear = null;
    }

    public boolean isEmpty(){
        if(this.rear == null){
            return true;
        }else{
            return false;
        }
    }

    public void enQueue(int value){
        QueueNode newNode = new QueueNode(value);
        if(this.rear == null){
            this.rear = this.front = newNode;
        }else{
            rear.next = newNode;
            rear = newNode;
        }
    }

    public void deQueue(){
        if(front == null){
            System.out.println("Queue is Empty");
        }else{
            front = front.next;
            if(front == null){
                this.rear = null;
            }
        }
    }

    public int peek(){
        if(front == null){
            System.out.println("Queue is Empty");
            return -1;
        }else{
            return front.data;
        }
    }

    public void printQueue(){
        if(front == null) {
            System.out.println("Queue is Empty");
        }else{
            QueueNode temp = front;
            while(temp != null){
                System.out.print(front.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }
}
