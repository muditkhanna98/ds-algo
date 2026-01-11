package stack;

public class CustomStack {
    private static final int STACK_CAPACITY = 101;
    private char[] chars = new char[STACK_CAPACITY];
    private int topIndex = -1;

    public void push(char character) {
        if (topIndex <= STACK_CAPACITY - 1) {
            topIndex++;
            chars[topIndex] = character;
        } else {
            System.out.println("Stack is full");
        }
    }

    public char pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return ' ';
        } else {
            char element = chars[topIndex];
            topIndex--;
            return element;
        }
    }

    public boolean isEmpty() {
        return topIndex == -1;
    }



}
