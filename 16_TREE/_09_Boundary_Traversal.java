import java.util.*;
class Node {
    int data;
    Node left;
    Node Right;

    Node(int data) {
        this.data = data;
        left = null;
        Right = null;
    }
}

public class _09_Boundary_Traversal {
    // Check leaf node
    static boolean isLeaf(Node root) {
        return root.left == null && root.Right == null;
    }

    // ANTI-CLOCKWISE

    static void printLeftBoundary(Node root) {

        Node temp = root.left;

        while (temp != null) {

            if (!isLeaf(temp))
                System.out.print(temp.data + " ");

            if (temp.left != null)
                temp = temp.left;
            else
                temp = temp.Right;
        }
    }

    static void printLeaves(Node root) {

        if (root == null)
            return;

        if (isLeaf(root)) {
            System.out.print(root.data + " ");
            return;
        }

        printLeaves(root.left);
        printLeaves(root.Right);
    }

    static void printRightBoundaryReverse(Node root) {

        Node temp = root.Right;
        Stack<Integer> stack = new Stack<>();

        while (temp != null) {

            if (!isLeaf(temp))
                stack.push(temp.data);

            if (temp.Right != null)
                temp = temp.Right;
            else
                temp = temp.left;
        }

        while (!stack.isEmpty())
            System.out.print(stack.pop() + " ");
    }

    static void antiClockwise(Node root) {

        if (root == null)
            return;

        System.out.print(root.data + " ");

        printLeftBoundary(root);
        printLeaves(root);
        printRightBoundaryReverse(root);
    }


    // CLOCKWISE 

    static void printRightBoundary(Node root) {

        Node temp = root.Right;
        while (temp != null) {
            if (!isLeaf(temp))
                System.out.print(temp.data + " ");
            if (temp.Right != null)
                temp = temp.Right;
            else
                temp = temp.left;
        }
    }

    static void printLeavesReverse(Node root) {

        if (root == null)
            return;
        if (isLeaf(root)) {
            System.out.print(root.data + " ");
            return;
        }

        printLeavesReverse(root.Right);
        printLeavesReverse(root.left);
    }

    static void printLeftBoundaryReverse(Node root) {

        Node temp = root.left;
        Stack<Integer> stack = new Stack<>();

        while (temp != null) {

            if (!isLeaf(temp))
                stack.push(temp.data);

            if (temp.left != null)
                temp = temp.left;
            else
                temp = temp.Right;
        }

        while (!stack.isEmpty())
            System.out.print(stack.pop() + " ");
    }

    static void clockwise(Node root) {

        if (root == null)
            return;

        System.out.print(root.data + " ");
        printRightBoundary(root);
        printLeavesReverse(root);
        printLeftBoundaryReverse(root);
    }


    public static void main(String[] args) {

        Node root = new Node(1);
        root.left = new Node(2);
        root.Right = new Node(3);
        root.left.left = new Node(4);
        root.left.Right = new Node(5);
        System.out.print("Anti-Clockwise Boundary Traversal: ");
        antiClockwise(root);
        System.out.println();
        System.out.print("Clockwise Boundary Traversal: ");
        clockwise(root);
    }
}