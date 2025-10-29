import java.util.Scanner;

public class LinearQueue {
    private int[] queue;
    private int front;
    private int rear;
    private int size;

    public LinearQueue(int size) {
        this.size = size;
        this.queue = new int[size];
        this.front = 0;  // starts at 0
        this.rear = 0;   // starts at 0
    }

    public void enqueue(int value) {
        if (rear == size) {
            System.out.println("Queue is full!");
            return;
        }
        queue[rear] = value;
        rear++;
        System.out.println(value + " inserted into queue.");
    }

    public void dequeue() {
        if (front == rear) {
            System.out.println("Queue is empty!");
            return;
        }

        int deletedValue = queue[front];
        for (int i = 0; i < rear - 1; i++) {  // shift elements left
            queue[i] = queue[i + 1];
        }
        rear--;
        System.out.println(deletedValue + " removed from queue.");
    }

    public void display() {
        if (front == rear) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.print("Queue elements: ");
        for (int i = front; i < rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }
}
