
import java.util.*;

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

public class _12_Maxm_Width_BT {

    static class NodeIndex {
        Node node;
        int index;

        NodeIndex(Node node, int index) {
            this.node = node;
            this.index = index;
        }
    }

    public static int Maxmwidth(Node root) {

        if (root == null) {
            return 0;
        }

        Queue<NodeIndex> q = new LinkedList<>();
        q.add(new NodeIndex(root, 0));

        int maxwidth = 0;

        while (!q.isEmpty()) {

            int size = q.size();
            int min = q.peek().index;

            int first = 0;
            int last = 0;

            for (int i = 0; i < size; i++) {

                NodeIndex p = q.poll();

                Node node = p.node;
                int currIndex = p.index - min;

                if (i == 0)
                    first = currIndex;

                if (i == size - 1)
                    last = currIndex;

                if (node.left != null)
                    q.add(new NodeIndex(node.left, 2 * currIndex + 1));

                if (node.right != null) {
                    q.add(new NodeIndex(node.right, 2 * currIndex + 2));
                }
            }

            maxwidth = Math.max(maxwidth, last - first + 1);
        }

        return maxwidth;
    }

    public static void main(String[] args) {

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.right.right = new Node(5);

        System.out.println("Maximum Width: " + Maxmwidth(root));
    }
}
