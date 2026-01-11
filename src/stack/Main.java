package stack;


import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class Main {
    static void main() {

        int[] arr = new int[]{4, 2, 14, 7, 1, 9};
        findNextSmallerElement(arr);
    }

    public static boolean validParenthesis(String str) {
        Deque<Character> stack = new ArrayDeque<>();
        boolean isMatching = false;

        for (char c : str.toCharArray()) {
            if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                isMatching = isOpenCloseMatch(stack.pop(), c);
            }
        }

        return isMatching && stack.isEmpty();
    }

    static boolean isOpenCloseMatch(char open, char close) {
        return (open == '(' && close == ')');
    }

    static void transFormExpressionToRPN(String expression) {
        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder str = new StringBuilder();

        for (char c : expression.toCharArray()) {
            if (c == '(') {
                stack.push(c);
            } else if (Character.isLetterOrDigit(c)) {
                str.append(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    str.append(stack.pop());
                }
                stack.pop();
            } else {
                stack.push(c);
            }
        }

        stack.forEach(el -> System.out.println(el));
        System.out.println(str);
    }

    static void findNextGreaterElement(int[] arr) {
        int[] ngeArray = new int[arr.length];

        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() < arr[i]) {
                stack.pop();
            }

            ngeArray[i] = stack.isEmpty() ? -1 : stack.peek();

            stack.push(arr[i]);
        }

        System.out.println(Arrays.toString(ngeArray));

    }


    static void findNextSmallerElement(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] nseArray = new int[arr.length];

        for (int i = arr.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() > arr[i]) {
                stack.pop();
            }

            nseArray[i] = stack.isEmpty() ? -1 : stack.peek();

            stack.push(arr[i]);
        }

        System.out.println(Arrays.toString(nseArray));
    }

    static void findTheLargestRectangeInHistogram(int[] arr){
        Deque<Integer> stack= new ArrayDeque<>();


    }


}
