import java.util.*;
class Node {
    int data;
    Node right;
    Node left;

    Node(int data) {
        this.data = data;
        right = null;
        left = null;
    }
}

public class _13_Maxm_PathSum {

    static int maxsum = Integer.MIN_VALUE;

    public static int maxpathsum(Node root) {
        maxgain(root);
        return maxsum;
    }

    public static int maxgain(Node root) {

        if (root == null) {
            return 0;
        }
        int leftgain = Math.max(0, maxgain(root.left));
        int rightgain = Math.max(0, maxgain(root.right));
        int currsum = root.data + leftgain + rightgain;
        maxsum = Math.max(maxsum, currsum);
        return root.data + Math.max(rightgain, leftgain);
    }

    public static void main(String[] args) {

        Node root = new Node(-10);
        root.left = new Node(9);
        root.right = new Node(20);
        root.right.left = new Node(15);
        root.right.right = new Node(7);

        System.out.print("Maximum path sum : ");
        System.out.println(maxpathsum(root));
    }
}
