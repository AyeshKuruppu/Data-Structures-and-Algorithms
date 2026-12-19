//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        LinkedList linkedList = new LinkedList();

        linkedList.insertAtFront(10);
        linkedList.insertAtFront(20);
        linkedList.insertAtFront(30);
        linkedList.insertAtFront(40);
        linkedList.insertAtFront(50);
        linkedList.insertAtFront(60);

        linkedList.printLinkedList();

        linkedList.insertAtEnd(5);
        linkedList.insertAtEnd(4);
        linkedList.insertAtEnd(3);
        linkedList.insertAtEnd(2);
        linkedList.insertAtEnd(1);

        linkedList.printLinkedList();

        linkedList.insertAtSpecificPoint(35,30);
        linkedList.printLinkedList();

        linkedList.deleteAtFront();
        linkedList.printLinkedList();

        linkedList.deleteAtEnd();
        linkedList.printLinkedList();

        linkedList.deleteAtSpecificPoint(20);
        linkedList.printLinkedList();
    }
}