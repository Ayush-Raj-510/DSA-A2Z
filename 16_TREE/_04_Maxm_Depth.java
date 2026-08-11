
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

public class _04_Maxm_Depth {

    public static int maxmdepth(Node root) {
        if (root == null) {
            return 0;
        }
        int lh = maxmdepth(root.left);
        int rh = maxmdepth(root.Right);
        return 1 + Math.max(lh, rh);
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.Right = new Node(3);
        root.left.left = new Node(4);
        root.left.Right = new Node(5);
        System.out.print("Maximum depth is : "+maxmdepth(root));
    }
}
