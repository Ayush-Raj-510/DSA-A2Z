class node {
    int data;
    node next;

    node(int data1, node next1) {
        data = data1;
        next = next1;
    }

    node(int data1) {
        data = data1;
        next = null;
    }
}

public class _01_Creating_LL {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4 };
        node y = new node(arr[2]);
        System.out.println("Memory reference of node : " + y);
        System.out.print("Data stored in node : " + y.data);
    }
}
