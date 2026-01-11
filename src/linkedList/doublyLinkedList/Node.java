package linkedList.doublyLinkedList;

public class Node {
    int value;
    Node next;
    Node prev;

    Node(int value) {
        this.value = value;
        this.prev = null;
        this.next = null;
    }
}
