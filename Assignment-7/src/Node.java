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

    Node findSuccessor(Node root, int key) {
        Node current = findNode(root, key);

        if (current == null) {
            System.out.println("Node " + key + " not found in BST.");
            return null;
        }

        if (current.left == null && current.right == null) {
            System.out.println("Node " + key + " is a leaf node, so it has no successor.");
            return null;
        }

        if (current.right != null)
            return findMin(current.right);

        Node successor = null;
        Node ancestor = root;
        while (ancestor != current) {
            if (key < ancestor.data) {
                successor = ancestor;
                ancestor = ancestor.left;
            } else {
                ancestor = ancestor.right;
            }
        }
        return successor;
    }

    Node findNode(Node root, int key) {
        if (root == null || root.data == key)
            return root;
        if (key < root.data)
            return findNode(root.left, key);
        else
            return findNode(root.right, key);
    }

    Node findMin(Node root) {
        while (root.left != null)
            root = root.left;
        return root;
    }

    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }
}