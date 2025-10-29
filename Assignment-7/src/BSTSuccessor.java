import java.util.Scanner;

public class BSTSuccessor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BST bst = new BST();
        Node root = null;

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        System.out.println("Enter elements to insert in BST:");
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            root = bst.insert(root, val);
        }

        System.out.print("\nInorder Traversal of BST: ");
        bst.inorder(root);

        System.out.print("\n\nEnter node value to find its successor: ");
        int key = sc.nextInt();

        Node successor = bst.findSuccessor(root, key);

        if (successor != null)
            System.out.println("Inorder Successor of " + key + " is: " + successor.data);
        else
            System.out.println("No successor exists for node " + key);

        sc.close();
    }
}
