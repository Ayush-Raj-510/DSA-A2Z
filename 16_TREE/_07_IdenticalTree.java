class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class _07_IdenticalTree {

    // Function to build preorder string
    public static String preorder(Node root) {
        if (root == null) {
            return "#"; // null marker
        }

        return root.data + "," + preorder(root.left) + "," + preorder(root.right);
    }

    
    public static boolean isIdentical(Node t1, Node t2) {
        String s1 = preorder(t1);
        String s2 = preorder(t2);

        return s1.equals(s2);
    }

    public static void main(String[] args) {

        // Tree 1
        Node t1 = new Node(1);
        t1.left = new Node(2);
        t1.right = new Node(3);

        // Tree 2
        Node t2 = new Node(1);
        t2.left = new Node(2);
        t2.right = new Node(3);

        if (isIdentical(t1, t2))
            System.out.println("Trees are identical");
        else
            System.out.println("Trees are not identical");
    }
}