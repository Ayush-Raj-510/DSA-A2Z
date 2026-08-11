class Node {
    int data;
    Node left;
    Node Right;

    Node(int data){
        this.data=data;
        left=null;
        Right=null;
    }
}
public class _01_Create_BTree {
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.Right = new Node(3);
        root.left.left = new Node(4);
        root.left.Right = new Node(5);
    }
}
