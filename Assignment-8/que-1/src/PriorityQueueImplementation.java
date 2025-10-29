import java.util.Scanner;

public class PriorityQueueImplementation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter capacity of Priority Queue: ");
        int capacity = sc.nextInt();

        PriorityQueue pq = new PriorityQueue(capacity);

        int choice;
        do {
            System.out.println("\n---- Priority Queue Menu ----");
            System.out.println("1. Insert (Enqueue)");
            System.out.println("2. Delete (Dequeue)");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter data: ");
                    int data = sc.nextInt();
                    System.out.print("Enter priority (lower = higher priority): ");
                    int priority = sc.nextInt();
                    pq.enqueue(data, priority);
                    break;

                case 2:
                    pq.dequeue();
                    break;

                case 3:
                    pq.display();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
