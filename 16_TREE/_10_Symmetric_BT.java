
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}

public class _10_Symmetric_BT {
    public static boolean isSymmetricHelp(Node left,Node right){
        if (left == null || right == null) {
            return left == right;
        }
        if (left.data != right.data) {
            return false;
        }
        return isSymmetricHelp(left.left, right.right) && isSymmetricHelp(left.right, right.left);
    }
    
    public static boolean isSymmetric(Node root) {
        if (root == null) {
            return root==null;
        }
        return isSymmetricHelp(root.left, root.right);
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(2);
        root.left.left = new Node(3);
        root.left.right = new Node(4);
        root.right.left = new Node(4);
        root.right.right = new Node(3);
        if (isSymmetric(root)) {
            System.out.print("Symmetric Binary Tree");
        } else {
            System.out.print("Not a Symmetric Binary Tree");
        }
    }
}
