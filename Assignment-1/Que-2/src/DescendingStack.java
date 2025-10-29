import java.util.Scanner;

public class DescendingStack {
    private int[] stack;
    private int top;
    private int SIZE;

    public DescendingStack(int size) {
        this.SIZE = size;
        this.stack = new int[size];
        this.top = SIZE; // Initialize top = SIZE (descending stack)
    }

    public void push(int value) {
        if (top == 0) {
            System.out.println("Stack Overflow! Cannot push " + value);
            return;
        }
        top--; // move top down
        stack[top] = value;
        System.out.println(value + " pushed into stack.");
    }

    public void pop() {
        if (top == SIZE) {
            System.out.println("Stack Underflow! No elements to pop.");
            return;
        }
        int value = stack[top];
        top++; // move top up
        System.out.println(value + " popped from stack.");
    }

    public void peek() {
        if (top == SIZE) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Top element: " + stack[top]);
        }
    }

    public void display() {
        if (top == SIZE) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.print("Stack elements (top to bottom): ");
        for (int i = top; i < SIZE; i++) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }
}
