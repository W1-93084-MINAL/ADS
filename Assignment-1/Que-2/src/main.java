import java.util.Scanner;

public class main{
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter size of stack: ");
    int size = sc.nextInt();

    DescendingStack ds = new DescendingStack(size);

    int choice;
    do {
        System.out.println("\n=== Descending Stack Menu ===");
        System.out.println("1. Push");
        System.out.println("2. Pop");
        System.out.println("3. Peek");
        System.out.println("4. Display");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter value to push: ");
                int val = sc.nextInt();
                ds.push(val);
                break;
            case 2:
                ds.pop();
                break;
            case 3:
                ds.peek();
                break;
            case 4:
                ds.display();
                break;
            case 5:
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    } while (choice != 5);

    sc.close();
}
}
