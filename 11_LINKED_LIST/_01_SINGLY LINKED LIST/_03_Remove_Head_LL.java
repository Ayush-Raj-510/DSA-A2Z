class node {
    int data;
    node next;

    node(int data1, node next1) {
        data = data1;
        next = next1;
    }

    node(int data2) {
        data = data2;
        next = null;
    }
}

public class _03_Remove_Head_LL {

    // Convert Array to Linked List
    public static node Array2LL(int arr[]) {
        node head = new node(arr[0]);
        node mover = head;
        for (int i = 1; i < arr.length; i++) {
            node temp = new node(arr[i]);
            mover.next = temp;
            mover = temp;
        }
        return head;
    }

    // Traverse Linked List
    public static void TraverseLL(node head) {
        node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // delete or remove head of the linked list
    public static node deletehead(node head) {
        if (head == null) {
            return head;
        }
        head = head.next;
        return head;

    }

    public static void main(String[] args) {
        int arr[] = { 25, 56, 78, 95, 54 };
        node head = deletehead(Array2LL(arr));
        TraverseLL(head);
    }
}
