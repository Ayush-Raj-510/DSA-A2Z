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
public class _06_Remove_value_LL {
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

    // delete or remove value node of the linked list
    public static node deletevalue(node head, int val) {
        if (head == null) {
            return head;
        }
        if (head.data == val) {
            head = head.next;
            return head;
        }
        node temp = head;
        node previous = null;
        while (temp != null) {
            if (temp.data == val) {
                previous.next = previous.next.next;
                break;
            }
            previous = temp;
            temp = temp.next;
        }
        return head;

    }

    public static void main(String[] args) {
        int arr[] = { 55, 23, 47, 96 };
        node x = Array2LL(arr);
        node deletevalue = deletevalue(x, 96);
        TraverseLL(deletevalue);
    }
}
