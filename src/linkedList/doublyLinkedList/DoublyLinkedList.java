package linkedList.doublyLinkedList;

public class DoublyLinkedList {
    Node head;
    Node tail;

    DoublyLinkedList() {
        this.head = null;
        this.tail = null;
    }

    public void insertAtIndex(int index, int value) {
        //1<->2<->()<->3<->4
        Node node = new Node(value);
        Node current = head;

        //Empty LinkedList
        if (head == null) {
            if (index == 0) {
                head = tail = node;
                return;
            } else {
                throw new IllegalArgumentException("LinkedList is empty");
            }
        }

        //Inserting at first place
        if (index == 0) {
            node.next = head;
            head.prev = node;
            head = node;
            return;
        }

        for (int i = 0; i < index - 1 && current.next != null; i++) {
            current = current.next;
        }

        // Insert at tail
        if (current.next == null) {
            current.next = node;
            node.prev = current;
            tail = node;
            return;
        }

        node.next = current.next;
        current.next.prev = node;
        current.next = node;
        node.prev = current;


    }

    public void delete(int value) {
        if (head == null) {
            throw new IllegalArgumentException("LinkedList is empty");
        }

        if (head.value == value && head.next == null) {
            head = tail = null;
            return;
        }

        if (head.value == value) {
            head = head.next;
            head.prev = null;
            return;
        }

        Node current = head;
        //1<->2<->3<->4
        while (current.next != null) {
            if (current.next.value == value) {

                if (current.next == tail) {
                    current.next = null;
                    tail = current;
                    return;
                }
                current.next = current.next.next;
                current.next.prev = current;

                return;
            }

            current = current.next;
        }

    }
}
