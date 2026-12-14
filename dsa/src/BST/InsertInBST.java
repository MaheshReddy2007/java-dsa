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

    static void printTree(Node root, int space) {
        if (root == null) {
            return;
        }

        space += 5;

        printTree(root.right, space);

        System.out.println();

        for (int i = 5; i < space; i++) {
            System.out.print(" ");
        }

        System.out.println(root.data);

        printTree(root.left, space);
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

        System.out.println("BST Inorder:");
        inorder(root);

        System.out.println("\n\nBinary Search Tree:");
        printTree(root, 0);
    }
}