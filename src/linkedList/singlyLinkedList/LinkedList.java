package linkedList.singlyLinkedList;

public class LinkedList {
    Node head;
    Node tail;

    public void insertAtFront(int value) {
        Node node = new Node(value);

        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head = node;
        }
    }

    public void insertAtEndWithoutTail(int value) {
        Node node = new Node(value);

        if (head == null) {
            head = node;
        } else {
            //1->2->3
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }

            current.next = node;
        }
    }

    public void insertAtEndWithTail(int value) {
        Node node = new Node(value);

        if (head == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
    }

    public void insertAfterK(int k, int value) {
        Node node = new Node(value);

        if (head == null) {
            head = tail = node;
        } else {
            Node current = head;
            for (int i = 0; i < k; i++) {
                if (current.next == null) {
                    throw new IllegalArgumentException("K is bigger than the size of the list");
                }
                current = current.next;
            }

            node.next = current.next;
            current.next = node;

            if (current == tail) {
                tail = node;
            }
        }
    }

    public void delete(int value) {
        //1-->2-->3-->4
        if (head == null) {
            throw new IllegalArgumentException("LinkedList is empty");
        } else if (head.value == value && head.next == null) {
            head = tail = null;
        } else if (head.value == value) {
            head = head.next;
        } else {
            Node current = head;

            while (current.next != null) {
                if (current.next.value == value) {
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

    public void reverseList() {
        //1->2->3->4->5
        //            pre c  n
        //1<-2<-3<-4<-5

        Node current = head;
        Node prev = null;
        Node next = null;

        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;

        }

        head = prev;
    }

}
