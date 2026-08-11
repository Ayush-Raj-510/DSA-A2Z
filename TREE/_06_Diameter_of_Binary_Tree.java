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

public class _06_Diameter_of_Binary_Tree {

    static int diameter = 0;

    // Function to calculate height and update diameter
    public static int height(Node root) {
        if (root == null) return 0;

        int lh = height(root.left);
        int rh = height(root.Right);

        // Update diameter
        diameter = Math.max(diameter, lh + rh);

        // Return height
        return 1 + Math.max(lh, rh);
    }

    // Function to get diameter
    public static int getDiameter(Node root) {
        diameter = 0;
        height(root);
        return diameter;
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.Right = new Node(3);
        root.left.left = new Node(4);
        root.left.Right = new Node(5);
        
        System.out.println("Diameter of binary tree is : "+getDiameter(root));
    }
}