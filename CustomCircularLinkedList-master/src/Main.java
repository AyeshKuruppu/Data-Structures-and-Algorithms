//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CircularLinkedList circularLinkedList = new CircularLinkedList();

        circularLinkedList.insertAtFront(50);
        circularLinkedList.insertAtFront(40);
        circularLinkedList.insertAtFront(30);
        circularLinkedList.insertAtFront(20);
        circularLinkedList.insertAtFront(10);

        circularLinkedList.displayItems();

        circularLinkedList.insertAtEnd(100);
        circularLinkedList.insertAtEnd(90);

        circularLinkedList.displayItems();

        circularLinkedList.deleteAtEnd();
        circularLinkedList.displayItems();

        circularLinkedList.deleteAtFront();
        circularLinkedList.displayItems();
    }
}