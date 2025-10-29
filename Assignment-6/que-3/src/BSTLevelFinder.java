import java.util.Scanner;

public class BSTLevelFinder {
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

        System.out.print("\n\nEnter node value to find its level: ");
        int key = sc.nextInt();

        int level = bst.getLevel(root, key);
        if (level != 0)
            System.out.println("Level (Depth) of node " + key + " is: " + level);
        else
            System.out.println("Node " + key + " not found in BST.");

        sc.close();
    }
}

