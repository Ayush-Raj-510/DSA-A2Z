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

    // Left boundary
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

    // Leaves: Left -> Right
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

    // Right boundary in reverse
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

        // Root
        System.out.print(root.data + " ");

        // Left boundary
        printLeftBoundary(root);

        // Leaves
        printLeaves(root);

        // Right boundary in reverse
        printRightBoundaryReverse(root);
    }


    // CLOCKWISE 

    // Right boundary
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

    // Leaves: Right -> Left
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

    // Left boundary in reverse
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

        // Root
        System.out.print(root.data + " ");

        // Right boundary
        printRightBoundary(root);

        // Leaves Right -> Left
        printLeavesReverse(root);

        // Left boundary in reverse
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