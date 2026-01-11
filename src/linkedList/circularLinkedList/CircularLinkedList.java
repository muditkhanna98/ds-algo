package linkedList.circularLinkedList;

public class CircularLinkedList {
    Node head;
    Node tail;

    CircularLinkedList() {
        this.head = null;
        this.tail = null;
    }

    public void insertAtEnd(int value) {

        //1-->2-->3-->4 ----> 1
        Node node = new Node(value);
        if (head == null) {
            head = tail = node;
            tail.next = head;
            return;
        }

        tail.next = node;
        tail = node;
        node.next = head;
    }

    public void deleteElement(int value) {
        if (head == null) {
            throw new IllegalArgumentException("LinkedList is empty");
        }

        // Case 1: Only one node
        if (head == tail && head.value == value) {
            head = tail = null;
            return;
        }

        // Case 2: Deleting head with more nodes
        if (head.value == value) {
            head = head.next;
            tail.next = head; // keep list circular
            return;
        }

        // Case 3: Delete from middle or tail
        Node current = head;

        while (current.next != head) {
            if (current.next.value == value) {

                // If deleting tail
                if (current.next == tail) {
                    tail = current;
                }

                current.next = current.next.next;
                return;
            }

            current = current.next;
        }
    }
}
