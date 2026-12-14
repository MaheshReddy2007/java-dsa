package BST;

public class InsertInBST {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node insert(Node root, int value) {
        Node newNode = new Node(value);

        if (root == null) {
            return newNode;
        }

        Node current = root;
        Node previous = null;

        while (current != null) {
            previous = current;

            if (value < current.data) {
                current = current.left;
            } else if (value > current.data) {
                current = current.right;
            } else {
                return root;
            }
        }

        if (value < previous.data) {
            previous.left = newNode;
        } else {
            previous.right = newNode;
        }

        return root;
    }

    static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        Node root = null;

        root = insert(root, 50);
        root = insert(root, 30);
        root = insert(root, 70);
        root = insert(root, 20);
        root = insert(root, 40);
        root = insert(root, 60);
        root = insert(root, 80);

        System.out.println("BST after insertion:");
        inorder(root);
    }
}