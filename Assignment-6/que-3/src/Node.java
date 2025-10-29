import java.util.Scanner;
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

class BST {
    Node root;

    Node insert(Node root, int data) {
        if (root == null)
            return new Node(data);
        if (data < root.data)
            root.left = insert(root.left, data);
        else if (data > root.data)
            root.right = insert(root.right, data);
        return root;
    }

    int getLevel(Node root, int key) {
        return getLevelUtil(root, key, 1);  // Start from level 1
    }

    int getLevelUtil(Node root, int key, int level) {
        if (root == null)
            return 0;  // Key not found

        if (root.data == key)
            return level;
        int downlevel = getLevelUtil(root.left, key, level + 1);
        if (downlevel != 0)
            return downlevel;

        return getLevelUtil(root.right, key, level + 1);
    }

    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }
}