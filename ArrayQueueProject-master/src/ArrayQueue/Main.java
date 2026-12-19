package ArrayQueue;

public class Main {
    public static void main(String[] args) {

        ArrayQueue arrayQueue = new ArrayQueue(5);

        arrayQueue.enQueue(10);
        arrayQueue.enQueue(20);
        arrayQueue.enQueue(30);
        arrayQueue.enQueue(40);
        arrayQueue.enQueue(50);

        arrayQueue.printQueue();

        arrayQueue.deQueue();
        arrayQueue.printQueue();

        System.out.println(arrayQueue.peek());
    }
}
