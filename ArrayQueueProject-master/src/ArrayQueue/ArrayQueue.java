package ArrayQueue;

public class ArrayQueue {

    int[] queue;
    int front;
    int rear;
    int capacity;
    int count;

    public ArrayQueue(int size){
        this.queue = new int[size];
        this.front = 0;
        this.rear = -1;
        this.capacity = size;
        this.count = 0;
    }

    public boolean isEmpty(){
        if(count == 0){
            return true;
        }else{
            return false;
        }
    }

    public boolean isFull(){
        if(count == capacity){
            return true;
        }else{
            return false;
        }
    }

    public void enQueue(int element){
        if(isFull()){
            System.out.println("Queue is Overflow");
            return;
        }else{
            rear = rear + 1;
            queue[rear] = element;
            count++;
        }
    }

    public void deQueue(){
        if(isEmpty()){
            System.out.println("Queue is Underflow");
            return;
        }else{
            front = front + 1;
            count--;
        }
    }

    public int peek(){
        if(isEmpty()){
            System.out.println("Queue is Underflow");
            return -1;
        }else{
            return queue[front];
        }
    }

    public void printQueue(){
        if(isEmpty()) {
            System.out.println("Queue is Underflow");
        }else{
            for(int i=front; i<=rear; i++){
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }
}
