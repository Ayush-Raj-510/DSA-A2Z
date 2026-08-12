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

public class _08_ZIG_ZAG_TRAVERSAL {

    static void zigZag(Node root) {
        if (root == null)
            return;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        boolean leftToRight = true;
        while (!q.isEmpty()) {
            int size = q.size();
            int[] level = new int[size];
            for (int i = 0; i < size; i++) {
                Node temp = q.poll();
                int index;
                if (leftToRight)
                    index = i;
                else
                    index = size - 1 - i;
                level[index] = temp.data;
                if (temp.left != null)
                    q.add(temp.left);
                if (temp.Right != null)
                    q.add(temp.Right);
            }
            for (int i = 0; i < size; i++)
                System.out.print(level[i] + " ");
            leftToRight = !leftToRight;
        }
    }

    public static void main(String[] args) {

        Node root = new Node(1);
        root.left = new Node(2);
        root.Right = new Node(3);
        root.left.left = new Node(4);
        root.left.Right = new Node(5);
        root.Right.left = new Node(6);
        System.out.print("Zig Zag Traversal : ");
        zigZag(root);
    }
}