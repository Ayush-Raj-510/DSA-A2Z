import java.util.*;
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

public class _03_BFS_TRAVERSALS {

    static void levelOrder(Node root) {
        if (root == null)
            return;
        Queue <Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node temp = q.poll();
            System.out.print(temp.data + " ");
            if (temp.left != null)
                q.add(temp.left);
            if (temp.Right != null)
                q.add(temp.Right);
        }
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.Right = new Node(3);
        root.left.left = new Node(4);
        root.left.Right = new Node(5);
        System.out.println("LevelOrder Traversal : ");
        levelOrder(root);
    }
}


