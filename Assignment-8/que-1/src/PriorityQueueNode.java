import java.util.Scanner;

class PriorityQueueNode {
    int data;
    int priority;

    public PriorityQueueNode(int data, int priority) {
        this.data = data;
        this.priority = priority;
    }
}

class PriorityQueue {
    private PriorityQueueNode[] queue;
    private int size;
    private int capacity;

    public PriorityQueue(int capacity) {
        this.capacity = capacity;
        this.queue = new PriorityQueueNode[capacity];
        this.size = 0;
    }

    public void enqueue(int data, int priority) {
        if (size == capacity) {
            System.out.println("Priority Queue is full!");
            return;
        }

        PriorityQueueNode newNode = new PriorityQueueNode(data, priority);
        queue[size++] = newNode;
        System.out.println("Inserted: " + data + " (Priority: " + priority + ")");
    }

    public void dequeue() {
        if (size == 0) {
            System.out.println("Priority Queue is empty!");
            return;
        }

        int highestPriorityIndex = findHighestPriorityIndex();
        System.out.println("Deleted: " + queue[highestPriorityIndex].data +
                " (Priority: " + queue[highestPriorityIndex].priority + ")");

        for (int i = highestPriorityIndex; i < size - 1; i++) {
            queue[i] = queue[i + 1];
        }
        size--;
    }

    private int findHighestPriorityIndex() {
        int highest = 0;
        for (int i = 1; i < size; i++) {
            if (queue[i].priority < queue[highest].priority) {
                highest = i;
            } else if (queue[i].priority == queue[highest].priority &&
                    queue[i].data < queue[highest].data) {
                highest = i;
            }
        }
        return highest;
    }

    public void display() {
        if (size == 0) {
            System.out.println("Priority Queue is empty!");
            return;
        }
        System.out.println("\nPriority Queue Elements:");
        for (int i = 0; i < size; i++) {
            System.out.println("Data: " + queue[i].data + " | Priority: " + queue[i].priority);
        }
    }
}


