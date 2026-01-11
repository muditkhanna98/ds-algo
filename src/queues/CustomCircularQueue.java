package queues;

public class CustomCircularQueue {
    private final int MAX_SIZE = 20;
    private int[] arr = new int[MAX_SIZE];
    private int front = 0;
    private int rear = -1;
    private int currentSize = 0;

    public void enqueue(int val) {
        if (currentSize == MAX_SIZE) {
            System.out.println("Queue is full");
        } else {
            rear = (rear + 1) % MAX_SIZE;
            arr[rear] = val;
            currentSize++;
        }
    }

    public int dequeue() {
        if (currentSize == 0) {
            System.out.println("Queue is empty");
            return -1;
        } else {
            int removedVal = arr[front];   // store the current front value
            front = (front + 1) % MAX_SIZE;
            currentSize--;
            return removedVal;
        }
    }
}
