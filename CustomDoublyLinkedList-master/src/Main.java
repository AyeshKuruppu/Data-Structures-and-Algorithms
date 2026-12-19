//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        DoublyLinkedList doublyLinkedList = new DoublyLinkedList();

        doublyLinkedList.insertAtBeginning(50);
        doublyLinkedList.insertAtBeginning(40);
        doublyLinkedList.insertAtBeginning(30);
        doublyLinkedList.insertAtBeginning(20);
        doublyLinkedList.insertAtBeginning(10);

        doublyLinkedList.forwardTraves();
        doublyLinkedList.backwardTraves();

        doublyLinkedList.insertAtEnd(60);
        doublyLinkedList.insertAtEnd(70);
        doublyLinkedList.insertAtEnd(80);
        doublyLinkedList.insertAtEnd(90);
        doublyLinkedList.insertAtEnd(100);

        doublyLinkedList.forwardTraves();
        doublyLinkedList.backwardTraves();

        doublyLinkedList.deleteAtFront();
        doublyLinkedList.forwardTraves();
        doublyLinkedList.backwardTraves();

        doublyLinkedList.deleteAtEnd();
        doublyLinkedList.forwardTraves();
        doublyLinkedList.backwardTraves();
    }
}