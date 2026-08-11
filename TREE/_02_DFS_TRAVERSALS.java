// Types of DFS Traversal (Depth First Search)
// | Traversal | Order               | Use Case            |
// | --------- | ------------------- | ------------------- |
// | Preorder  | Root → Left → Right | Copy tree           |
// | Inorder   | Left → Root → Right | Sorted output (BST) |
// | Postorder | Left → Right → Root | Delete tree         |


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

public class _02_DFS_TRAVERSALS {
    static void Preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        Preorder(root.left);
        Preorder(root.Right);
    }

    static void Inorder(Node root) {
        if (root == null) {
            return;
        }
        Inorder(root.left);
        System.out.print(root.data + " ");
        Inorder(root.Right);
    }

    static void Postorder(Node root) {
        if (root == null) {
            return;
        }
        Postorder(root.left);
        Postorder(root.Right);
        System.out.print(root.data + " ");
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.Right = new Node(3);
        root.left.left = new Node(4);
        root.left.Right = new Node(5);
        System.out.println("PreOrder Traversal : ");
        Preorder(root);
        System.out.println();
        System.out.println("InOrder Traversal : ");
        Inorder(root);
        System.out.println();
        System.out.println("PostOrder Traversal : ");
        Postorder(root);
    }
}

