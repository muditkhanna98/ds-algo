package linkedList.circularLinkedList;

public class Main {
    static void main() {
        CircularLinkedList circularLinkedList = new CircularLinkedList();
        circularLinkedList.insertAtEnd(1);
        circularLinkedList.insertAtEnd(2);
        circularLinkedList.insertAtEnd(3);
        circularLinkedList.insertAtEnd(4);

        circularLinkedList.deleteElement(4);
    }
}
