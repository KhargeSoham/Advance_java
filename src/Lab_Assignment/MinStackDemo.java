package Lab_Assignment;

import java.util.Stack;

class MinStack {

    private Stack<Integer> mainStack;
    private Stack<Integer> minStack;

    public MinStack() {
        mainStack = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int x) {
        mainStack.push(x);
        if (minStack.isEmpty() || x <= minStack.peek()) {
            minStack.push(x);
        }
    }

    public int pop() {
        if (mainStack.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        int removed = mainStack.pop();
        if (removed == minStack.peek()) {
            minStack.pop();
        }
        return removed;
    }

    public int top() {
        if (mainStack.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return mainStack.peek();
    }

    public boolean isEmpty() {
        return mainStack.isEmpty();
    }

    public int getMin() {
        if (minStack.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return minStack.peek();
    }
}

public class MinStackDemo {

    public static void main(String[] args) {

        MinStack stack = new MinStack();

        stack.push(5);
        stack.push(3);
        stack.push(7);
        stack.push(2);

        System.out.println("Minimum element: " + stack.getMin());
        stack.pop();
        System.out.println("Minimum after pop: " + stack.getMin());
    }
}

