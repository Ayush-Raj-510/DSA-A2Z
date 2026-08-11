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
public class _04_Remove_Tail_LL {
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

    // delete or remove tail of the linked list
    public static node deletetail(node head) {
        node temp = head;
        if (head == null || head.next == null) {
            return null;
        }
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
        return head;

    }
    
    public static void main(String[] args) {
        int arr[] = { 45, 89, 47, 63, 21 };
        node tailremove = deletetail(Array2LL(arr));
        TraverseLL(tailremove);
    }
}
